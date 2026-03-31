package com.pao.laboratory06.exercise3.interfaces;

public interface PlataOnline {
    void autentificare(String user, String parola);
    double consultareSold();
    boolean efectuarePlata(double suma);

    default boolean trimiteSMS(String mesaj) {
        throw new UnsupportedOperationException("Această entitate nu are capabilitate SMS.");
    }
}
