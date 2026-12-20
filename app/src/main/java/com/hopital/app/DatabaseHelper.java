package com.hopital.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

/** Gère la base SQLite locale : création des tables + CRUD. */
public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "hopital.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE patients (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nom TEXT, age INTEGER, telephone TEXT, maladie TEXT)");
        db.execSQL("CREATE TABLE medecins (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nom TEXT, specialite TEXT)");
        db.execSQL("CREATE TABLE rendezvous (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "patient_id INTEGER, medecin_id INTEGER, date_rdv TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS patients");
        db.execSQL("DROP TABLE IF EXISTS medecins");
        db.execSQL("DROP TABLE IF EXISTS rendezvous");
        onCreate(db);
    }

    // ================= PATIENTS =================
    public void savePatient(Patient p) {
        ContentValues v = new ContentValues();
        v.put("nom", p.nom); v.put("age", p.age);
        v.put("telephone", p.telephone); v.put("maladie", p.maladie);
        SQLiteDatabase db = getWritableDatabase();
        if (p.id == 0) db.insert("patients", null, v);
        else db.update("patients", v, "id=?", new String[]{String.valueOf(p.id)});
    }

    public ArrayList<Patient> getPatients() {
        ArrayList<Patient> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM patients ORDER BY nom", null);
        while (c.moveToNext())
            list.add(new Patient(c.getInt(0), c.getString(1), c.getInt(2), c.getString(3), c.getString(4)));
        c.close();
        return list;
    }

    public void deletePatient(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("rendezvous", "patient_id=?", new String[]{String.valueOf(id)});
        db.delete("patients", "id=?", new String[]{String.valueOf(id)});
    }

    // ================= MEDECINS =================
    public void saveDoctor(Doctor d) {
        ContentValues v = new ContentValues();
        v.put("nom", d.nom); v.put("specialite", d.specialite);
        SQLiteDatabase db = getWritableDatabase();
        if (d.id == 0) db.insert("medecins", null, v);
        else db.update("medecins", v, "id=?", new String[]{String.valueOf(d.id)});
    }

    public ArrayList<Doctor> getDoctors() {
        ArrayList<Doctor> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery("SELECT * FROM medecins ORDER BY nom", null);
        while (c.moveToNext())
            list.add(new Doctor(c.getInt(0), c.getString(1), c.getString(2)));
        c.close();
        return list;
    }

    public void deleteDoctor(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("rendezvous", "medecin_id=?", new String[]{String.valueOf(id)});
        db.delete("medecins", "id=?", new String[]{String.valueOf(id)});
    }

    // ================= RENDEZ-VOUS =================
    public void saveAppointment(Appointment a) {
        ContentValues v = new ContentValues();
        v.put("patient_id", a.patientId); v.put("medecin_id", a.doctorId);
        v.put("date_rdv", a.date);
        SQLiteDatabase db = getWritableDatabase();
        if (a.id == 0) db.insert("rendezvous", null, v);
        else db.update("rendezvous", v, "id=?", new String[]{String.valueOf(a.id)});
    }

    public ArrayList<Appointment> getAppointments() {
        ArrayList<Appointment> list = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery(
                "SELECT r.id, r.patient_id, r.medecin_id, r.date_rdv, p.nom, m.nom " +
                "FROM rendezvous r " +
                "JOIN patients p ON p.id = r.patient_id " +
                "JOIN medecins m ON m.id = r.medecin_id " +
                "ORDER BY r.date_rdv", null);
        while (c.moveToNext())
            list.add(new Appointment(c.getInt(0), c.getInt(1), c.getInt(2),
                    c.getString(3), c.getString(4), c.getString(5)));
        c.close();
        return list;
    }

    public void deleteAppointment(int id) {
        getWritableDatabase().delete("rendezvous", "id=?", new String[]{String.valueOf(id)});
    }
}
