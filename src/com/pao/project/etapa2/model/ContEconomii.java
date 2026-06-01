package com.pao.project.etapa2.model;

import com.pao.project.etapa2.exception.FonduriInsuficienteException;

public class ContEconomii extends ContBancar {
    private double dobandaProcent;

    public ContEconomii(double fonduri, String iban, int idClient, double dobandaProcent) {
        super(fonduri, iban, idClient);
        this.dobandaProcent = dobandaProcent;
    }

    public double getDobandaProcent() {
        return dobandaProcent;
    }

    public void adaugaDobanda() {
        double dob = fonduri * dobandaProcent;
        depune(dob);
        System.out.println("A fost adaugata o dobanda de " + dob + " in contul de economii: " + iban);
    }

    @Override
    public void retrage(double suma) throws FonduriInsuficienteException {
        if (suma > fonduri) {
            throw new FonduriInsuficienteException("Fonduri insuficiente in contul de economii: " + iban);
        }
        fonduri -= suma;
        System.out.println("S-au retras " + suma + " din contul de economii: " + iban);
    }

    @Override
    public String toString() {
        return "ContEconomii{iban='" + iban + "', fonduri=" + fonduri + ", dobandaProcent=" + dobandaProcent + "}";
    }
}
