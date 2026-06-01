package com.pao.project.etapa2.exception;

public class ContInexistentException extends RuntimeException {
    public ContInexistentException(String iban) {
        super("Contul cu iban: " + iban + " nu exista!");
    }
}
