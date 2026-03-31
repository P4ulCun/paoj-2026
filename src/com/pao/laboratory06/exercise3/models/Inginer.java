package com.pao.laboratory06.exercise3.models;

import com.pao.laboratory06.exercise3.interfaces.PlataOnline;

public class Inginer extends Angajat implements PlataOnline, Comparable<Inginer> {
    private double soldBancar;

    public Inginer(String nume, String prenume, String telefon, double salariu, double soldBancar) {
        super(nume, prenume, telefon, salariu);
        this.soldBancar = soldBancar;
    }

    @Override
    public void autentificare(String user, String parola) {
        if (user == null || user.trim().isEmpty() || parola == null || parola.trim().isEmpty()) {
            throw new IllegalArgumentException("Userul și parola nu pot fi nule sau goale.");
        }
        System.out.println("Inginerul " + nume + " s-a autentificat cu succes.");
    }

    @Override
    public double consultareSold() {
        return this.soldBancar;
    }

    @Override
    public boolean efectuarePlata(double suma) {
        if (suma <= 0) {
            throw new IllegalArgumentException("Suma pentru plată trebuie să fie strict pozitivă.");
        }
        if (soldBancar >= suma) {
            soldBancar -= suma;
            System.out.println("Plată efectuată: " + suma);
            return true;
        }
        System.out.println("Fonduri insuficiente pentru plata de " + suma);
        return false;
    }

    @Override
    public int compareTo(Inginer o) {
        if (this.nume == null) return -1;
        if (o.nume == null) return 1;
        return this.nume.compareTo(o.nume);
    }

    @Override
    public String toString() {
        return "Inginer{" + "nume='" + nume + '\'' + ", salariu=" + salariu + '}';
    }
}
