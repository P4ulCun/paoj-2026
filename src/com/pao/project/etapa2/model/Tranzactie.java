package com.pao.project.etapa2.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Tranzactie implements Comparable<Tranzactie> {
    private int id;
    private final double suma;
    private final LocalDateTime timp;
    private final String giving;
    private final String receiving;
    private final String tipTranzactie;

    /** Constructor pentru tranzactii noi (inainte de persistare in DB). */
    public Tranzactie(double suma, LocalDateTime timp, String giving, String receiving, String tipTranzactie) {
        this.id = 0;
        this.suma = suma;
        this.timp = timp;
        this.giving = giving;
        this.receiving = receiving;
        this.tipTranzactie = tipTranzactie;
    }

    /** Constructor pentru tranzactii incarcate din baza de date. */
    public Tranzactie(int id, double suma, LocalDateTime timp, String giving, String receiving, String tipTranzactie) {
        this.id = id;
        this.suma = suma;
        this.timp = timp;
        this.giving = giving;
        this.receiving = receiving;
        this.tipTranzactie = tipTranzactie;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSuma() {
        return suma;
    }

    public LocalDateTime getTimp() {
        return timp;
    }

    public String getGiving() {
        return giving;
    }

    public String getReceiving() {
        return receiving;
    }

    public String getTipTranzactie() {
        return tipTranzactie;
    }

    @Override
    public String toString() {
        return "Tranzactie{id=" + id +
                ", tip='" + tipTranzactie + '\'' +
                ", suma=" + suma +
                ", dataOra=" + timp +
                ", contSursa='" + (giving != null ? giving : "CASH") + '\'' +
                ", contDestinatie='" + (receiving != null ? receiving : "CASH") + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tranzactie that = (Tranzactie) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Tranzactie o) {
        return this.timp.compareTo(o.timp);
    }
}
