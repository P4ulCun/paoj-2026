package com.pao.laboratory07.exercise2.models;

public final class ComandaStandard extends Comanda {
    private double pret;

    public ComandaStandard(String nume, double pret) {
        super(nume);
        this.pret = pret;
    }

    @Override
    public double pretFinal() {
        return this.pret;
    }

    @Override
    public String descriere() {
        return "STANDARD: " + nume + ", pret: " + String.format("%.2f", pretFinal()) + " lei [" + state + "]";
    }
}
