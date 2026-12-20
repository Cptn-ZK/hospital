package com.hopital.app;

public class Appointment {
    public int id;
    public int patientId;
    public int doctorId;
    public String date;
    public String patientNom;
    public String doctorNom;

    public Appointment(int id, int patientId, int doctorId, String date,
                       String patientNom, String doctorNom) {
        this.id = id; this.patientId = patientId; this.doctorId = doctorId;
        this.date = date; this.patientNom = patientNom; this.doctorNom = doctorNom;
    }

    @Override
    public String toString() {
        return date + "\n" + patientNom + "  →  Dr " + doctorNom;
    }
}
