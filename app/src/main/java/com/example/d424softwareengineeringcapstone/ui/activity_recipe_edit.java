package com.example.d424softwareengineeringcapstone.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.Oil;
import com.example.d424softwareengineeringcapstone.entities.Recipe;
import com.example.d424softwareengineeringcapstone.entities.RecipeOil;
import com.example.d424softwareengineeringcapstone.entities.RecipeView;
import com.example.d424softwareengineeringcapstone.entities.SapType;
import com.example.d424softwareengineeringcapstone.entities.WeightUnit;
import com.example.d424softwareengineeringcapstone.calculator.SapCalculator;
import com.example.d424softwareengineeringcapstone.calculator.NaohCalculator;
import com.example.d424softwareengineeringcapstone.calculator.KohCalculator;
import com.example.d424softwareengineeringcapstone.calculator.Koh90Calculator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class activity_recipe_edit extends AppCompatActivity {

    private Repository repository;
    private int recipeId = -1;

    private EditText edtName, edtTotalOil, edtSuperfat, edtWaterPct;
    private Spinner spnSapType, spnInputUnit;
    private LinearLayout containerOils;
    private TextView txtResults;

    private final List<Oil> allOils = new ArrayList<>();
    private final List<String> oilNames = new ArrayList<>();

    private RecipeView lastView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_edit);
        repository = Repository.getInstance(getApplication());

        allOils.addAll(repository.getAllOils());
        for (Oil o : allOils) oilNames.add(o.getName());

        edtName = findViewById(R.id.edtName);
        edtTotalOil = findViewById(R.id.edtTotalOil);
        edtSuperfat = findViewById(R.id.edtSuperfat);
        edtWaterPct = findViewById(R.id.edtWaterPct);

        spnSapType = findViewById(R.id.spnSapType);
        spnInputUnit = findViewById(R.id.spnInputUnit);
        containerOils = findViewById(R.id.containerOils);
        txtResults = findViewById(R.id.txtResults);

        ArrayAdapter<String> sapAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                new String[]{"NaOH", "KOH", "KOH 90%"});
        sapAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnSapType.setAdapter(sapAdapter);

        ArrayAdapter<String> unitAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,
                new String[]{"Grams", "Ounces", "Pounds"});
        unitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnInputUnit.setAdapter(unitAdapter);
        spnInputUnit.setSelection(0);

        findViewById(R.id.btnAddOil).setOnClickListener(v -> addOilRow(null, 0));
        findViewById(R.id.btnCalculate).setOnClickListener(v -> calculate());
        findViewById(R.id.btnSave).setOnClickListener(v -> save());
        findViewById(R.id.btnCancel).setOnClickListener(v -> finish());

        recipeId = getIntent().getIntExtra("recipeId", -1);
        if (recipeId != -1) {
            loadRecipe();
        } else {
            edtWaterPct.setText("38");
            addOilRow(null, 0);
        }

        if (recipeId != -1) {
            findViewById(R.id.btnDelete).setOnClickListener(v -> showDeleteDialog());
        }
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Recipe")
                .setMessage("Delete " + edtName.getText().toString().trim() + " and all associated data? This cannot be undone.")
                .setPositiveButton("Delete", (d, w) -> {
                    String name = edtName.getText().toString().trim();
                    repository.deleteRecipeViewByName(name);
                    repository.deleteRecipeOilsByRecipeId(recipeId);

                    double totalOil = parseDoubleSafe(edtTotalOil.getText().toString(), "Total Oil", 0, 100000);
                    double superfat = parseDoubleSafe(edtSuperfat.getText().toString(), "Superfat", 0, 50);

                    Recipe recipe = new Recipe(name, getSapType(), totalOil, superfat, "", null);
                    recipe.setId(recipeId);
                    repository.deleteRecipe(recipe);
                    Toast.makeText(activity_recipe_edit.this, "Deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void loadRecipe() {
        Recipe recipe = repository.getRecipeById(recipeId);
        if (recipe == null) return;
        edtName.setText(recipe.getName());
        SapType recipeSapType = recipe.getSapType();
        int sapSelection = (recipeSapType == SapType.KOH) ? 1
                : (recipeSapType == SapType.KOH_90) ? 2 : 0;
        spnSapType.setSelection(sapSelection);
        spnInputUnit.setSelection(0);
        edtTotalOil.setText(String.valueOf(recipe.getOilAmountTotal()));
        edtSuperfat.setText(String.valueOf(recipe.getSuperfatValue()));

        if (recipe.getWaterPercentage() != null) {
            edtWaterPct.setText(String.valueOf(recipe.getWaterPercentage()));
        } else {
            edtWaterPct.setText("38");
        }

        List<RecipeOil> links = repository.getRecipeOilsByRecipeId(recipeId);
        for (RecipeOil link : links) {
            Oil oil = repository.getOilById(link.getOilId());
            addOilRow(oil, link.getPercentage());
        }
        if (links.isEmpty()) addOilRow(null, 0);
    }

    private int indexOfOil(Oil selected) {
        if (selected == null) return -1;
        for (int i = 0; i < allOils.size(); i++) {
            if (allOils.get(i).getId() == selected.getId()) return i;
        }
        return -1;
    }

    private void addOilRow(Oil selected, double pct) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        row.setLayoutParams(rowParams);

        Spinner sp = new Spinner(this);
        ArrayAdapter<String> ad = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, oilNames);
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp.setAdapter(ad);
        if (selected != null) {
            int idx = indexOfOil(selected);
            if (idx >= 0) sp.setSelection(idx);
        }
        LinearLayout.LayoutParams spParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 2f);
        sp.setLayoutParams(spParams);

        EditText et = new EditText(this);
        et.setHint("Percent");
        et.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        if (pct > 0) et.setText(String.valueOf(pct));
        LinearLayout.LayoutParams etParams = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        et.setLayoutParams(etParams);

        Button btnRemove = new Button(this);
        btnRemove.setText("X");
        btnRemove.setOnClickListener(v -> containerOils.removeView(row));
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        btnRemove.setLayoutParams(btnParams);

        row.addView(sp);
        row.addView(et);
        row.addView(btnRemove);
        containerOils.addView(row);
    }

    private String parseDoubleError(String raw, String label, double min, double max) {
        if (raw == null || raw.trim().isEmpty()) {
            return label + " is required";
        }
        String s = raw.trim();
        if (!s.matches("^\\d*\\.?\\d+$")) {
            return label + " must be a number";
        }
        double v = Double.parseDouble(s);
        if (v < min || v > max) {
            return label + " must be between " + min + " and " + max;
        }
        return null;
    }

    private double parseDoubleSafe(String raw, String label, double min, double max) {
        String err = parseDoubleError(raw, label, min, max);
        if (err != null) {
            Toast.makeText(this, err, Toast.LENGTH_LONG).show();
            return 0.0;
        }
        return Double.parseDouble(raw.trim());
    }

    private SapType getSapType() {
        int pos = spnSapType.getSelectedItemPosition();
        if (pos == 1) {
            return SapType.KOH;
        } else if (pos == 2) {
            return SapType.KOH_90;
        }
        return SapType.NaOH;
    }

    private WeightUnit getInputUnit() {
        return WeightUnit.values()[spnInputUnit.getSelectedItemPosition()];
    }

    private String formatWeight(double grams) {
        double oz = WeightUnit.fromGrams(grams, WeightUnit.OUNCES);
        double lb = WeightUnit.fromGrams(grams, WeightUnit.POUNDS);
        return String.format(Locale.getDefault(), "%.2f g | %.2f oz | %.2f lb",
                grams, oz, lb);
    }

    private List<RecipeOil> collectLinks() {
        List<RecipeOil> links = new ArrayList<>();
        for (int i = 0; i < containerOils.getChildCount(); i++) {
            View row = containerOils.getChildAt(i);
            if (!(row instanceof LinearLayout)) continue;
            LinearLayout r = (LinearLayout) row;
            Spinner sp = (Spinner) r.getChildAt(0);
            EditText et = (EditText) r.getChildAt(1);
            int idx = sp.getSelectedItemPosition();
            if (idx < 0 || idx >= allOils.size()) continue;
            Oil oil = allOils.get(idx);
            String pctStr = et.getText().toString().trim();
            if (pctStr.isEmpty()) continue;
            try {
                double pct = Double.parseDouble(pctStr);
                if (pct <= 0) continue;
                links.add(new RecipeOil(0, oil.getId(), pct));
            } catch (NumberFormatException ignored) {
                Toast.makeText(this, "Percent for " + oil.getName() + " must be a number", Toast.LENGTH_SHORT).show();
                return null;
            }
        }
        return links;
    }

    private double sumPercentages(List<RecipeOil> links) {
        double sum = 0;
        for (RecipeOil l : links) sum += l.getPercentage();
        return sum;
    }

    private void calculate() {
        String errMsg = parseDoubleError(edtTotalOil.getText().toString(), "Total Oil", 0, 100000);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }
        errMsg = parseDoubleError(edtSuperfat.getText().toString(), "Superfat", 0, 50);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }
        errMsg = parseDoubleError(edtWaterPct.getText().toString(), "Water %", 0, 100);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }

        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) name = "Recipe";
        double totalOil = parseDoubleSafe(edtTotalOil.getText().toString(), "Total Oil", 0, 100000);
        double superfat = parseDoubleSafe(edtSuperfat.getText().toString(), "Superfat", 0, 50);
        double waterPct = parseDoubleSafe(edtWaterPct.getText().toString(), "Water %", 0, 100);
        SapType sapType = getSapType();
        WeightUnit inputUnit = getInputUnit();
        double totalOilGrams = WeightUnit.toGrams(totalOil, inputUnit);
        List<RecipeOil> links = collectLinks();
        if (links == null) return;

        if (links.isEmpty()) {
            Toast.makeText(this, "Add at least one oil", Toast.LENGTH_SHORT).show();
            return;
        }
        double sum = sumPercentages(links);
        if (sum < 99.9 || sum > 100.1) {
            Toast.makeText(this, "Percentages must sum to 100 (currently " + sum + ")", Toast.LENGTH_SHORT).show();
            return;
        }

        RecipeView view = repository.calculateRecipeView(new Recipe(name, sapType, totalOilGrams, superfat, "", waterPct), links);
        lastView = view;

        double water = totalOilGrams * (waterPct / 100.0);

        StringBuilder sb = new StringBuilder();
        SapCalculator displayCalc;
        if (sapType == SapType.KOH) {
            displayCalc = new KohCalculator(0);
        } else if (sapType == SapType.KOH_90) {
            displayCalc = new Koh90Calculator(0);
        } else {
            displayCalc = new NaohCalculator(0);
        }
        String lyeLabel = displayCalc.getLabel();
        sb.append("Lye (").append(lyeLabel).append("): ")
                .append(formatWeight(view.getLye())).append("\n");
        sb.append("Water (").append(String.format("%.1f%%)", waterPct)).append(": ")
                .append(formatWeight(water)).append("\n");
        sb.append("Superfat: ").append(String.format("%.1f%%", superfat)).append("\n");
        sb.append("Total Oil: ").append(formatWeight(totalOilGrams)).append("\n\n");
        sb.append("Oil Amounts:\n");
        for (int i = 0; i < containerOils.getChildCount(); i++) {
            View row = containerOils.getChildAt(i);
            if (!(row instanceof LinearLayout)) continue;
            LinearLayout r = (LinearLayout) row;
            Spinner sp = (Spinner) r.getChildAt(0);
            EditText et = (EditText) r.getChildAt(1);

            int idx = sp.getSelectedItemPosition();
            if (idx < 0 || idx >= allOils.size()) continue;

            Oil oil = allOils.get(idx);
            double pct = parseDoubleSafe(et.getText().toString(), "Percent", 0, 100);
            if (pct <= 0) continue;

            double oilAmount = totalOilGrams * (pct / 100.0);
            sb.append(String.format("  %s: %s (%.1f%%)\n", oil.getName(), formatWeight(oilAmount), pct));
        }

        sb.append("\nQuality Metrics:\n");
        sb.append("Hardness (Recommended Range: 29 - 54): ").append(String.format("%.1f", view.getHardness())).append("\n");
        sb.append("Cleansing (Recommended Range: 12 - 22): ").append(String.format("%.1f", view.getCleansing())).append("\n");
        sb.append("Conditioning (Recommended Range: 44 - 69): ").append(String.format("%.1f", view.getConditioning())).append("\n");
        sb.append("Bubbly Lather (Recommended Range: 14 - 46): ").append(String.format("%.1f", view.getBubblyLather())).append("\n");
        sb.append("Creamy Lather (Recommended Range: 16 - 48): ").append(String.format("%.1f", view.getCreamyLather())).append("\n");
        sb.append("Iodine (Recommended Range: 41 - 70): ").append(String.format("%.1f", view.getIodine())).append("\n");
        sb.append("INS (Recommended Range: 136 - 165): ").append(String.format("%.1f", view.getIns())).append("\n");

        txtResults.setText(sb.toString());
    }

    private void save() {
        String errMsg = parseDoubleError(edtTotalOil.getText().toString(), "Total Oil", 0, 100000);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }
        errMsg = parseDoubleError(edtSuperfat.getText().toString(), "Superfat", 0, 50);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }
        errMsg = parseDoubleError(edtWaterPct.getText().toString(), "Water %", 0, 100);
        if (errMsg != null) {
            Toast.makeText(this, errMsg, Toast.LENGTH_SHORT).show();
            return;
        }

        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            edtName.setError("Required");
            edtName.requestFocus();
            return;
        }
        double totalOil = parseDoubleSafe(edtTotalOil.getText().toString(), "Total Oil", 0, 100000);
        double superfat = parseDoubleSafe(edtSuperfat.getText().toString(), "Superfat", 0, 50);
        double waterPct = parseDoubleSafe(edtWaterPct.getText().toString(), "Water %", 0, 100);
        SapType sapType = getSapType();
        WeightUnit inputUnit = getInputUnit();
        double totalOilGrams = WeightUnit.toGrams(totalOil, inputUnit);
        List<RecipeOil> links = collectLinks();
        if (links == null) return;

        if (links.isEmpty()) {
            Toast.makeText(this, "Add at least one oil", Toast.LENGTH_SHORT).show();
            return;
        }
        double sum = sumPercentages(links);
        if (sum < 99.9 || sum > 100.1) {
            Toast.makeText(this, "Percentages must sum to 100", Toast.LENGTH_SHORT).show();
            return;
        }
        for (RecipeOil l : links) l.setRecipeId(recipeId == -1 ? 0 : recipeId);

        Recipe recipe = new Recipe(name, sapType, totalOilGrams, superfat, "", waterPct);

        if (recipeId == -1) {
            recipeId = (int) repository.insertRecipeWithOils(recipe, links);
            recipe.setId(recipeId);
        } else {
            recipe.setId(recipeId);
            repository.updateRecipe(recipe);
            repository.deleteRecipeOilsByRecipeId(recipeId);
            for (RecipeOil l : links) l.setRecipeId(recipeId);
            repository.insertRecipeOils(links);
        }
        repository.deleteRecipeViewsByName(name);
        RecipeView view = repository.calculateRecipeView(recipe, links);
        repository.insertRecipeView(view);

        Toast.makeText(activity_recipe_edit.this, "Saved", Toast.LENGTH_SHORT).show();
        finish();
    }
}