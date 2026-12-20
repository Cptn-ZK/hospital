package com.hopital.app;

public class Doctor {
    public int id;
    public String nom;
    public String specialite;

    public Doctor(int id, String nom, String specialite) {
        this.id = id; this.nom = nom; this.specialite = specialite;
    }

    @Override
    public String toString() { return "Dr " + nom; }
}
