package com.pao.laboratory06.exercise2.models;

import com.pao.laboratory06.exercise2.TipColaborator;
import com.pao.laboratory06.exercise2.interfaces.PersoanaFizica;

import java.util.Scanner;

public class PFAColaborator extends Colaborator implements PersoanaFizica {
    private double cheltuieliLunare;
    private static final double MinimBrut = 48600;

    @Override
    public void citeste(Scanner in) {
        this.nume = in.next();
        this.prenume = in.next();
        this.venitBrut = in.nextDouble();
        this.cheltuieliLunare = in.nextDouble();
    }

    @Override
    public double calculeazaVenitNetAnual() {
        double venitNetAnualCalcul = (venitBrut - cheltuieliLunare) * 12;
        double impozit = 0.10 * venitNetAnualCalcul;

        double cass;
        if (venitNetAnualCalcul < 6 * MinimBrut) {
            cass = 0.10 * (6 * MinimBrut);
        } else if (venitNetAnualCalcul <= 72 * MinimBrut) {
            cass = 0.10 * venitNetAnualCalcul;
        } else {
            cass = 0.10 * (72 * MinimBrut);
        }

        double cas;
        if (venitNetAnualCalcul < 12 * MinimBrut) {
            cas = 0;
        } else if (venitNetAnualCalcul <= 24 * MinimBrut) {
            cas = 0.25 * (12 * MinimBrut);
        } else {
            cas = 0.25 * (24 * MinimBrut);
        }

        return venitNetAnualCalcul - impozit - cass - cas;
    }

    @Override
    public TipColaborator getTip() {
        return TipColaborator.PFA;
    }
}
