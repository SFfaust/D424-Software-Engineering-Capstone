package com.example.d424softwareengineeringcapstone.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.Recipe;

import java.util.ArrayList;
import java.util.List;

public class activity_recipe_list extends AppCompatActivity {

    private Repository repository;
    private ListView listView;
    private EditText edtSearch;
    private final List<Recipe> allRecipes = new ArrayList<>();
    private final List<Recipe> filteredRecipes = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);
        repository = Repository.getInstance(getApplication());

        listView = findViewById(R.id.listRecipes);
        edtSearch = findViewById(R.id.edtSearch);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Recipe r = filteredRecipes.get(position);
            Intent intent = new Intent(this, activity_recipe_edit.class);
            intent.putExtra("recipeId", r.getId());
            startActivity(intent);
        });

        findViewById(R.id.btnAddRecipe).setOnClickListener(v ->
                startActivity(new Intent(this, activity_recipe_edit.class)));
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Search filter
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRecipes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadRecipes();
    }

    private void loadRecipes() {
        allRecipes.clear();
        allRecipes.addAll(repository.getAllRecipes());
        filterRecipes("");
    }

    private void filterRecipes(String query) {
        filteredRecipes.clear();
        names.clear();

        if (query == null || query.isEmpty()) {
            filteredRecipes.addAll(allRecipes);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Recipe recipe : allRecipes) {
                if (recipe.getName().toLowerCase().contains(lowerQuery)) {
                    filteredRecipes.add(recipe);
                }
            }
        }

        for (Recipe r : filteredRecipes) {
            names.add(r.getName());
        }
        adapter.notifyDataSetChanged();
    }
}