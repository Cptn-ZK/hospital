package com.hopital.app;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import java.util.ArrayList;

/** CRUD des patients : clic = modifier, clic long = supprimer. */
public class PatientActivity extends Activity {
    private DatabaseHelper db;
    private EditText etNom, etAge, etTel, etMaladie;
    private ListView listView;
    private ArrayList<Patient> patients;
    private int selectedId = 0;   // 0 = nouveau patient

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient);
        db = new DatabaseHelper(this);

        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        etTel = findViewById(R.id.etTel);
        etMaladie = findViewById(R.id.etMaladie);
        listView = findViewById(R.id.listView);

        findViewById(R.id.btnSave).setOnClickListener(v -> save());

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            Patient p = patients.get(pos);
            selectedId = p.id;
            etNom.setText(p.nom);
            etAge.setText(String.valueOf(p.age));
            etTel.setText(p.telephone);
            etMaladie.setText(p.maladie);
            Toast.makeText(this, "Modifiez puis cliquez sur Enregistrer", Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemLongClickListener((parent, view, pos, id) -> {
            db.deletePatient(patients.get(pos).id);
            Toast.makeText(this, "Patient supprimé", Toast.LENGTH_SHORT).show();
            clearForm();
            refresh();
            return true;
        });
        refresh();
    }

    private void save() {
        String nom = etNom.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        if (TextUtils.isEmpty(nom) || TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, "Nom et âge obligatoires", Toast.LENGTH_SHORT).show();
            return;
        }
        db.savePatient(new Patient(selectedId, nom, Integer.parseInt(ageStr),
                etTel.getText().toString().trim(), etMaladie.getText().toString().trim()));
        Toast.makeText(this, "Enregistré", Toast.LENGTH_SHORT).show();
        clearForm();
        refresh();
    }

    private void clearForm() {
        selectedId = 0;
        etNom.setText(""); etAge.setText(""); etTel.setText(""); etMaladie.setText("");
    }

    private void refresh() {
        patients = db.getPatients();
        ArrayList<String> lines = new ArrayList<>();
        for (Patient p : patients)
            lines.add(p.nom + " (" + p.age + " ans)\nTél : " + p.telephone + " | " + p.maladie);
        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lines));
    }
}
