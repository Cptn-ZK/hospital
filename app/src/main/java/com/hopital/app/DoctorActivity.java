package com.hopital.app;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import java.util.ArrayList;

/** CRUD des médecins : clic = modifier, clic long = supprimer. */
public class DoctorActivity extends Activity {
    private DatabaseHelper db;
    private EditText etNom, etSpecialite;
    private ListView listView;
    private ArrayList<Doctor> doctors;
    private int selectedId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor);
        db = new DatabaseHelper(this);

        etNom = findViewById(R.id.etNom);
        etSpecialite = findViewById(R.id.etSpecialite);
        listView = findViewById(R.id.listView);

        findViewById(R.id.btnSave).setOnClickListener(v -> save());

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            Doctor d = doctors.get(pos);
            selectedId = d.id;
            etNom.setText(d.nom);
            etSpecialite.setText(d.specialite);
        });

        listView.setOnItemLongClickListener((parent, view, pos, id) -> {
            db.deleteDoctor(doctors.get(pos).id);
            Toast.makeText(this, "Médecin supprimé", Toast.LENGTH_SHORT).show();
            clearForm();
            refresh();
            return true;
        });
        refresh();
    }

    private void save() {
        String nom = etNom.getText().toString().trim();
        if (TextUtils.isEmpty(nom)) {
            Toast.makeText(this, "Nom obligatoire", Toast.LENGTH_SHORT).show();
            return;
        }
        db.saveDoctor(new Doctor(selectedId, nom, etSpecialite.getText().toString().trim()));
        Toast.makeText(this, "Enregistré", Toast.LENGTH_SHORT).show();
        clearForm();
        refresh();
    }

    private void clearForm() {
        selectedId = 0;
        etNom.setText(""); etSpecialite.setText("");
    }

    private void refresh() {
        doctors = db.getDoctors();
        ArrayList<String> lines = new ArrayList<>();
        for (Doctor d : doctors) lines.add("Dr " + d.nom + "\nSpécialité : " + d.specialite);
        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lines));
    }
}
