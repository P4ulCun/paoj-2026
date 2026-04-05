package com.pao.project.etapa1.model;

import com.pao.project.etapa1.exception.FonduriInsuficienteException;

public class ContCurent extends ContBancar {
    public ContCurent(double fonduri, String iban, int idClient) {
        super(fonduri, iban, idClient);
    }

    @Override
    public void retrage(double suma) throws FonduriInsuficienteException {
        if (suma > fonduri) {
            throw new FonduriInsuficienteException("Fonduri insuficiente in contul curent: " + iban);
        }

        fonduri -= suma;
        System.out.println("S-au retras " + suma + " din contul curent: " + iban);
    }

    @Override
    public String toString() {
        return "ContCurent{" +
                "fonduri=" + fonduri +
                ", iban='" + iban + '\'' +
                '}';
    }
}
