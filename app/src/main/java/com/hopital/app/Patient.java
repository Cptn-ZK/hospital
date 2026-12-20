package com.hopital.app;

public class Patient {
    public int id;
    public String nom;
    public int age;
    public String telephone;
    public String maladie;

    public Patient(int id, String nom, int age, String telephone, String maladie) {
        this.id = id; this.nom = nom; this.age = age;
        this.telephone = telephone; this.maladie = maladie;
    }

    @Override
    public String toString() { return nom; }
}
