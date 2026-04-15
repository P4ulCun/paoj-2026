package com.pao.laboratory07.exercise3.models;

public final class ComandaGratuita extends Comanda {
    public ComandaGratuita(String nume, String client) {
        super(nume, client);
    }

    @Override
    public double pretFinal() {
        return 0.0;
    }

    @Override
    public String descriere() {
        return "GIFT: " + nume + ", gratuit [" + state + "] - client: " + client;
    }

    @Override
    public String descriereAlt() {
        return "GIFT: " + nume + ", gratuit - client: " + client;
    }

}
