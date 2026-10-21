package com.example.d424softwareengineeringcapstone.ui;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.d424softwareengineeringcapstone.R;
import com.example.d424softwareengineeringcapstone.database.Repository;
import com.example.d424softwareengineeringcapstone.entities.Oil;

public class activity_oil_edit extends AppCompatActivity {

    private Repository repository;
    private int oilId = -1;

    private EditText edtName, edtSapKoh, edtSapNaoh, edtIodine, edtIns;
    private EditText edtLauric, edtMyristic, edtPalmitic, edtStearic, edtRicinoleic, edtOleic, edtLinoleic, edtLinolenic;
    private EditText edtLyeKoh, edtLyeNaoh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oil_edit);
        repository = Repository.getInstance(getApplication());

        edtName = findViewById(R.id.edtName);
        edtSapKoh = findViewById(R.id.edtSapKoh);
        edtSapNaoh = findViewById(R.id.edtSapNaoh);
        edtIodine = findViewById(R.id.edtIodine);
        edtIns = findViewById(R.id.edtIns);
        edtLauric = findViewById(R.id.edtLauric);
        edtMyristic = findViewById(R.id.edtMyristic);
        edtPalmitic = findViewById(R.id.edtPalmitic);
        edtStearic = findViewById(R.id.edtStearic);
        edtRicinoleic = findViewById(R.id.edtRicinoleic);
        edtOleic = findViewById(R.id.edtOleic);
        edtLinoleic = findViewById(R.id.edtLinoleic);
        edtLinolenic = findViewById(R.id.edtLinolenic);
        edtLyeKoh = findViewById(R.id.edtLyeKoh);
        edtLyeNaoh = findViewById(R.id.edtLyeNaoh);

        oilId = getIntent().getIntExtra("oilId", -1);
        if (oilId != -1) {
            Oil oil = repository.getOilById(oilId);
            if (oil != null) {
                edtName.setText(oil.getName());
                set(edtSapKoh, oil.getSapValueKoh());
                set(edtSapNaoh, oil.getSapValueNaoh());
                set(edtIodine, oil.getIodineValue());
                set(edtIns, oil.getIns());
                set(edtLauric, oil.getLauric());
                set(edtMyristic, oil.getMyristic());
                set(edtPalmitic, oil.getPalmitic());
                set(edtStearic, oil.getStearic());
                set(edtRicinoleic, oil.getRicinoleic());
                set(edtOleic, oil.getOleic());
                set(edtLinoleic, oil.getLinoleic());
                set(edtLinolenic, oil.getLinolenic());
                set(edtLyeKoh, oil.getLyeKoh());
                set(edtLyeNaoh, oil.getLyeNaoh());
            }
        }

        findViewById(R.id.btnSave).setOnClickListener(v -> save());
        findViewById(R.id.btnCancel).setOnClickListener(v -> finish());
    }

    private void set(EditText e, double v) {
        e.setText(String.valueOf(v));
    }

    private double get(EditText e) {
        String s = e.getText().toString().trim();
        if (s.isEmpty()) return 0.0;
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }

    private void save() {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show();
            return;
        }
        Oil oil = new Oil(
                name,
                get(edtSapKoh),
                get(edtSapNaoh),
                get(edtIodine),
                get(edtIns),
                get(edtLauric),
                get(edtMyristic),
                get(edtPalmitic),
                get(edtStearic),
                get(edtRicinoleic),
                get(edtOleic),
                get(edtLinoleic),
                get(edtLinolenic),
                get(edtLyeKoh),
                get(edtLyeNaoh)
        );
        if (oilId != -1) {
            oil.setId(oilId);
            repository.updateOil(oil);
        } else {
            repository.insertOil(oil);
        }
        finish();
    }
}