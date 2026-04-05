package com.pao.project.etapa1.model;

import java.time.LocalDate;

public class Banca {
    private String nume;
    private String locatie;
    private LocalDate dataDeschidere;

    public Banca(String nume, String locatie) {
        this.nume = nume;
        this.locatie = locatie;
        this.dataDeschidere = LocalDate.now();
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getLocatie() {
        return locatie;
    }

    public void setLocatie(String locatie) {
        this.locatie = locatie;
    }

    public LocalDate getDataDeschidere() {
        return dataDeschidere;
    }
}
