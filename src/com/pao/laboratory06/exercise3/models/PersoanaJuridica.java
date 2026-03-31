package com.pao.laboratory06.exercise3.models;

import com.pao.laboratory06.exercise3.interfaces.PlataOnlineSMS;

import java.util.*;

public class PersoanaJuridica extends Persoana implements PlataOnlineSMS {
    private List<String> smsTrimise;
    private double soldBancar;

    public PersoanaJuridica(String nume, String prenume, String telefon, double soldBancar) {
        super(nume, prenume, telefon);
        this.soldBancar = soldBancar;
        this.smsTrimise = new ArrayList<>();
    }

    @Override
    public void autentificare(String user, String parola) {
        if (user == null || user.trim().isEmpty() || parola == null || parola.trim().isEmpty()) {
            throw new IllegalArgumentException("Userul și parola nu pot fi nule sau goale.");
        }
        System.out.println("Compania " + nume + " s-a autentificat cu succes.");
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
            return true;
        }
        return false;
    }

    @Override
    public boolean trimiteSMS(String mesaj) {
        if (this.telefon == null || this.telefon.trim().isEmpty()) {
            System.out.println("Eroare: Persoana juridică " + nume + " nu are un număr de telefon valid.");
            return false;
        }
        if (mesaj == null || mesaj.trim().isEmpty()) {
            System.out.println("Eroare: Mesajul SMS este invalid.");
            return false;
        }

        System.out.println("SMS trimis către " + this.telefon + ": " + mesaj);
        smsTrimise.add(mesaj);
        return true;
    }

    public List<String> getSmsTrimise() {
        return smsTrimise;
    }
}
