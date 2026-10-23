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
import com.example.d424softwareengineeringcapstone.entities.Oil;

import java.util.ArrayList;
import java.util.List;

public class activity_oil_list extends AppCompatActivity {

    private Repository repository;
    private ListView listView;
    private EditText edtSearch;
    private final List<Oil> allOils = new ArrayList<>();
    private final List<Oil> filteredOils = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oil_list);
        repository = Repository.getInstance(getApplication());

        listView = findViewById(R.id.listOils);
        edtSearch = findViewById(R.id.edtSearch);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Oil oil = filteredOils.get(position);
            Intent intent = new Intent(this, activity_oil_edit.class);
            intent.putExtra("oilId", oil.getId());
            startActivity(intent);
        });

        findViewById(R.id.btnAddOil).setOnClickListener(v ->
                startActivity(new Intent(this, activity_oil_edit.class)));
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Search filter
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterOils(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOils();
    }

    private void loadOils() {
        allOils.clear();
        allOils.addAll(repository.getAllOils());
        filterOils("");
    }

    private void filterOils(String query) {
        filteredOils.clear();
        names.clear();

        if (query == null || query.isEmpty()) {
            filteredOils.addAll(allOils);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Oil oil : allOils) {
                if (oil.getName().toLowerCase().contains(lowerQuery)) {
                    filteredOils.add(oil);
                }
            }
        }

        for (Oil o : filteredOils) {
            names.add(o.getName());
        }
        adapter.notifyDataSetChanged();
    }
}