package com.pao.laboratory09.exercise3;

import java.util.LinkedList;
import java.util.Queue;

public class CoadaTranzactii {
    private static final int MAX_CAPACITY = 5;
    private final Queue<Tranzactie> banda = new LinkedList<>();

    public synchronized void adauga(Tranzactie t, int atmId) throws InterruptedException {
        while (banda.size() == MAX_CAPACITY) {
            System.out.println("[ATM-" + atmId + "] astept loc...");
            wait();
        }
        banda.add(t);
        notifyAll();
    }

    public synchronized Tranzactie extrage(ProcessorThread p) throws InterruptedException {
        while (banda.isEmpty() && p.activ) {
            wait();
        }

        if (banda.isEmpty() && !p.activ) {
            return null;
        }

        Tranzactie t = banda.poll();
        notifyAll();
        return t;
    }

    public synchronized boolean esteGoala() {
        return banda.isEmpty();
    }
}
