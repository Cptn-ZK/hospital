package com.hopital.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

/** Écran d'accueil : menu vers les 3 modules. */
public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ((Button) findViewById(R.id.btnPatients)).setOnClickListener(
                v -> startActivity(new Intent(this, PatientActivity.class)));
        ((Button) findViewById(R.id.btnDoctors)).setOnClickListener(
                v -> startActivity(new Intent(this, DoctorActivity.class)));
        ((Button) findViewById(R.id.btnAppointments)).setOnClickListener(
                v -> startActivity(new Intent(this, AppointmentActivity.class)));
    }
}
