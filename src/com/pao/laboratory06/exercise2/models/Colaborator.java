package com.pao.laboratory06.exercise2.models;

import com.pao.laboratory06.exercise2.TipColaborator;
import com.pao.laboratory06.exercise2.interfaces.IOperatiiCitireScriere;

public abstract class Colaborator implements IOperatiiCitireScriere {
    protected String nume;
    protected String prenume;
    protected double venitBrut;

    public abstract double calculeazaVenitNetAnual();

    public abstract TipColaborator getTip();

    @Override
    public void afiseaza() {
        System.out.printf("%s: %s %s, venit net anual: %.2f lei\n",
                getTip(), nume, prenume, calculeazaVenitNetAnual());
    }

    @Override
    public String tipContract() {
        return getTip().name();
    }
}
