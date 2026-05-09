package com.pao.laboratory09.exercise3;

public class ProcessorThread implements Runnable {
    public volatile boolean activ = true;
    private final CoadaTranzactii banda;

    public ProcessorThread(CoadaTranzactii banda) {
        this.banda = banda;
    }

    @Override
    public void run() {
        while (activ || !banda.esteGoala()) {
            try {
                Tranzactie t = banda.extrage(this);
                if (t != null) {
                    System.out.printf("[Processor] Factura #%d - %.2f RON | %s%n",
                            t.getId(), t.getSuma(), t.getData());
                    Thread.sleep(80);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
