package com.pao.project.etapa1.exception;

public class ContInexistentException extends RuntimeException {
    public ContInexistentException(String message) {
        super("Contul cu iban: " + message + " nu exista!");
    }
}
