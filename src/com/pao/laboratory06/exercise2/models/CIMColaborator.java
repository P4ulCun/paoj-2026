package com.pao.laboratory06.exercise2.models;

import com.pao.laboratory06.exercise2.TipColaborator;
import com.pao.laboratory06.exercise2.interfaces.PersoanaFizica;

import java.util.Scanner;

public class CIMColaborator extends Colaborator implements PersoanaFizica {
    private boolean bonus;

    @Override
    public void citeste(Scanner in) {
        this.nume = in.next();
        this.prenume = in.next();
        this.venitBrut = in.nextDouble();

        if (in.hasNext("DA") || in.hasNext("NU")) {
            this.bonus = in.next().equals("DA");
        } else {
            this.bonus = false;
        }
    }

    @Override
    public double calculeazaVenitNetAnual() {
        double venitNetAnual = venitBrut * 12 * 0.55;
        if (areBonus()) {
            venitNetAnual += venitNetAnual * 0.10;
        }
        return venitNetAnual;
    }

    @Override
    public TipColaborator getTip() {
        return TipColaborator.CIM;
    }

    @Override
    public boolean areBonus() {
        return this.bonus;
    }
}
