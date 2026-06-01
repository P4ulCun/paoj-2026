package com.pao.project.etapa2.model;

import java.time.LocalDate;
import java.util.Set;
import java.util.TreeSet;

public class ExtrasCont {
    private final String iban;
    private final LocalDate dataEmitere;
    private final LocalDate dataCautare;
    private final Set<Tranzactie> tranzactii;

    public ExtrasCont(String iban, LocalDate dataCautare) {
        this.iban = iban;
        this.dataEmitere = LocalDate.now();
        this.dataCautare = dataCautare;
        this.tranzactii = new TreeSet<>();
    }

    public void adaugaTranzactie(Tranzactie t) {
        this.tranzactii.add(t);
    }

    public void afiseazaExtras() {
        System.out.println("EXTRAS DE CONT: " + iban + " - Perioada: (" + dataCautare + " - " + dataEmitere + ")");
        for (Tranzactie t : tranzactii) {
            System.out.println(t);
        }
    }
}
