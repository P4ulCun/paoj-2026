package com.pao.project.etapa1.model;

import com.sun.source.tree.Tree;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

public class ExtrasCont {
    private String iban;
    private LocalDate dataEmitere;
    private LocalDate dataCautare;
    private Set<Tranzactie> tranzactii;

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
            System.out.println(t); // Se vor afișa automat în ordine cronologică
        }
    }
}
