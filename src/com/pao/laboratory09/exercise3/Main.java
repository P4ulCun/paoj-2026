package com.pao.laboratory09.exercise3;

public class Main {
    public static void main(String[] args) {
        CoadaTranzactii banda = new CoadaTranzactii();

        ATMThread atm1 = new ATMThread(1, banda);
        ATMThread atm2 = new ATMThread(2, banda);
        ATMThread atm3 = new ATMThread(3, banda);

        ProcessorThread processorThread = new ProcessorThread(banda);
        Thread consumatorThread = new Thread(processorThread);

        System.out.println("--- Incepere simulare ---");

        atm1.start();
        atm2.start();
        atm3.start();
        consumatorThread.start();

        try {
            atm1.join();
            atm2.join();
            atm3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread întrerupt din așteptare.");
        }

        processorThread.activ = false;

        synchronized (banda) {
            banda.notifyAll();
        }

        try {
            consumatorThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Toate tranzactiile procesate. Total: 12");
    }
}
