package com.example.d424softwareengineeringcapstone.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.Oil;

import java.util.ArrayList;
import java.util.List;

public class activity_oil_list extends AppCompatActivity {

    private Repository repository;
    private ListView listView;
    private final List<Oil> oils = new ArrayList<>();
    private final List<String> names = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oil_list);
        repository = Repository.getInstance(getApplication());

        listView = findViewById(R.id.listOils);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Oil oil = oils.get(position);
            Intent intent = new Intent(this, activity_oil_edit.class);
            intent.putExtra("oilId", oil.getId());
            startActivity(intent);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Oil oil = oils.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Delete Oil")
                    .setMessage("Delete " + oil.getName() + "?")
                    .setPositiveButton("Delete", (d, w) -> {
                        repository.deleteOil(oil);
                        loadOils();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });

        findViewById(R.id.btnAddOil).setOnClickListener(v ->
                startActivity(new Intent(this, activity_oil_edit.class)));
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOils();
    }

    private void loadOils() {
        oils.clear();
        names.clear();
        oils.addAll(repository.getAllOils());
        for (Oil o : oils) {
            names.add(o.getName());
        }
        adapter.notifyDataSetChanged();
    }
}