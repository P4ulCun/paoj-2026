package com.pao.laboratory09.exercise3;

public class ATMThread extends Thread {
    private final int id;
    private final CoadaTranzactii banda;

    public ATMThread(int id, CoadaTranzactii banda) {
        this.id = id;
        this.banda = banda;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 4; i++) {
                int txId = this.id * 100 + i;
                double suma = 10.0 + (Math.random() * 500);

                Tranzactie t = new Tranzactie(txId, suma, "2024-05-15");

                System.out.printf("[ATM-%d] trimite: Tranzactie #%d %.2f RON%n", this.id, txId, suma);
                banda.adauga(t, this.id);

                Thread.sleep(50);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
