package com.pao.laboratory07.exercise3.models;

public final class ComandaStandard extends Comanda {
    private double pret;

    public ComandaStandard(String nume, String client, double pret) {
        super(nume, client);
        this.pret = pret;
    }

    @Override
    public double pretFinal() {
        return this.pret;
    }

    @Override
    public String descriere() {
        return "STANDARD: " + nume + ", pret: " + String.format("%.2f", pretFinal()) + " lei [" + state + "] - client: " + client;
    }

    @Override
    public String descriereAlt() {
        return "STANDARD: " + nume + ", pret: " + String.format("%.2f", pretFinal()) + " lei - client: " + client;
    }
}
