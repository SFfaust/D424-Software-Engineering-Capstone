package com.example.d424softwareengineeringcapstone.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.Recipe;

import java.util.ArrayList;
import java.util.List;

public class activity_recipe_list extends AppCompatActivity {

    private Repository repository;
    private ListView listView;
    private final List<Recipe> recipes = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);
        repository = Repository.getInstance(getApplication());

        listView = findViewById(R.id.listRecipes);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe r = recipes.get(position);
            Intent intent = new Intent(this, activity_recipe_edit.class);
            intent.putExtra("recipeId", r.getId());
            startActivity(intent);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Recipe r = recipes.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Delete Recipe")
                    .setMessage("Delete " + r.getName() + "?")
                    .setPositiveButton("Delete", (d, w) -> {
                        repository.deleteRecipeOilsByRecipeId(r.getId());
                        repository.deleteRecipeViewsByName(r.getName());
                        repository.deleteRecipe(r);
                        loadRecipes();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });

        findViewById(R.id.btnAddRecipe).setOnClickListener(v ->
                startActivity(new Intent(this, activity_recipe_edit.class)));
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRecipes();
    }

    private void loadRecipes() {
        recipes.clear();
        names.clear();
        recipes.addAll(repository.getAllRecipes());
        for (Recipe r : recipes) {
            names.add(r.getName());
        }
        adapter.notifyDataSetChanged();
    }
}