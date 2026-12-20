package com.hopital.app;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import java.util.ArrayList;
import java.util.Calendar;

/** Gestion des rendez-vous : lie un patient à un médecin à une date. */
public class AppointmentActivity extends Activity {
    private DatabaseHelper db;
    private Spinner spPatient, spDoctor;
    private EditText etDate;
    private ListView listView;
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;
    private int selectedId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);
        db = new DatabaseHelper(this);

        spPatient = findViewById(R.id.spPatient);
        spDoctor = findViewById(R.id.spDoctor);
        etDate = findViewById(R.id.etDate);
        listView = findViewById(R.id.listView);

        // Calendrier au clic sur le champ date
        etDate.setFocusable(false);
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    etDate.setText(String.format("%02d/%02d/%04d", d, m + 1, y)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnSave).setOnClickListener(v -> save());

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            Appointment a = appointments.get(pos);
            selectedId = a.id;
            etDate.setText(a.date);
            for (int i = 0; i < patients.size(); i++)
                if (patients.get(i).id == a.patientId) spPatient.setSelection(i);
            for (int i = 0; i < doctors.size(); i++)
                if (doctors.get(i).id == a.doctorId) spDoctor.setSelection(i);
        });

        listView.setOnItemLongClickListener((parent, view, pos, id) -> {
            db.deleteAppointment(appointments.get(pos).id);
            Toast.makeText(this, "Rendez-vous supprimé", Toast.LENGTH_SHORT).show();
            clear();
            refresh();
            return true;
        });
        refresh();
    }

    private void save() {
        if (patients.isEmpty() || doctors.isEmpty()) {
            Toast.makeText(this, "Ajoutez d'abord un patient et un médecin", Toast.LENGTH_LONG).show();
            return;
        }
        String date = etDate.getText().toString().trim();
        if (TextUtils.isEmpty(date)) {
            Toast.makeText(this, "Choisissez une date", Toast.LENGTH_SHORT).show();
            return;
        }
        Patient p = (Patient) spPatient.getSelectedItem();
        Doctor d = (Doctor) spDoctor.getSelectedItem();
        db.saveAppointment(new Appointment(selectedId, p.id, d.id, date, p.nom, d.nom));
        Toast.makeText(this, "Rendez-vous enregistré", Toast.LENGTH_SHORT).show();
        clear();
        refresh();
    }

    private void clear() { selectedId = 0; etDate.setText(""); }

    private void refresh() {
        patients = db.getPatients();
        doctors = db.getDoctors();
        spPatient.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, patients));
        spDoctor.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, doctors));
        appointments = db.getAppointments();
        listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, appointments));
    }
}
