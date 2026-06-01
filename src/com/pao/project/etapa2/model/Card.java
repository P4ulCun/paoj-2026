package com.pao.project.etapa2.model;

import java.time.YearMonth;

public class Card {
    private final String cnpTitular;
    private final String numar;
    private final YearMonth dataExp;
    private final String securityCode;
    private final String iban;
    private String pin;
    private boolean esteBlocat;

    public Card(String cnpTitular, String numar, YearMonth dataExp, String securityCode, String iban, String pin) {
        this(cnpTitular, numar, dataExp, securityCode, iban, pin, false);
    }

    /** Constructor pentru carduri incarcate din baza de date. */
    public Card(String cnpTitular, String numar, YearMonth dataExp, String securityCode, String iban, String pin, boolean esteBlocat) {
        this.cnpTitular = cnpTitular;
        this.numar = numar;
        this.dataExp = dataExp;
        this.securityCode = securityCode;
        this.iban = iban;
        this.pin = pin;
        this.esteBlocat = esteBlocat;
    }

    public String getCnpTitular() {
        return cnpTitular;
    }

    public String getNumar() {
        return numar;
    }

    public YearMonth getDataExp() {
        return dataExp;
    }

    public String getSecurityCode() {
        return securityCode;
    }

    public String getIban() {
        return iban;
    }

    public String getPin() {
        return pin;
    }

    public boolean esteBlocat() {
        return esteBlocat;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setBlocat(boolean esteBlocat) {
        this.esteBlocat = esteBlocat;
    }

    @Override
    public String toString() {
        return "Card{numar='" + numar + "', cnpTitular='" + cnpTitular + "', iban='" + iban + "', esteBlocat=" + esteBlocat + "}";
    }
}
