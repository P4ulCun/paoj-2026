package com.pao.project.etapa1.model;

import com.pao.project.etapa1.exception.FonduriInsuficienteException;

public abstract class ContBancar implements Tranzactionabila {
    protected double fonduri;
    protected final String iban;
    private final int idClient;
    private boolean esteActiv;

    public ContBancar(double fonduri, String iban, int idClient) {
        this.fonduri = fonduri;
        this.iban = iban;
        this.idClient = idClient;

        if (fonduri < 0) {
            this.fonduri = 0;
        }
    }

    public int getIdClient() { return idClient; }

    public double getFonduri() {
        return fonduri;
    }

    public String getIban() {
        return iban;
    }

    public boolean esteActiv() {
        return esteActiv;
    }

    public void setActiv(boolean esteActiv) {
        this.esteActiv = esteActiv;
    }

    @Override
    public void depune(double suma) {
        if (suma <= 0) {
            System.out.println("Suma depusa trebuie sa fie mai mare decat 0!");
            return;
        }

        this.fonduri += suma;
        System.out.println("Au fost depusi " + suma + " in contul: " + iban);
    }

    @Override
    public abstract void retrage(double suma) throws FonduriInsuficienteException;

    @Override
    public String toString() {
        return "ContBancar{" +
                "fonduri=" + fonduri +
                ", iban='" + iban + '\'' +
                ", idClient=" + idClient +
                '}';
    }
}
