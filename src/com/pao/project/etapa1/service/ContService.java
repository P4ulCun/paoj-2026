package com.pao.project.etapa1.service;

import com.pao.project.etapa1.exception.ContInexistentException;
import com.pao.project.etapa1.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;

public class ContService {
    private Map<String, ContBancar> conturiDupaIban;
    private Map<String, List<ContBancar>> conturiDupaClient;
    private Map<String, Card> carduri;
    private List<Tranzactie> istoricTranzactii;
 
    private static int contorCard = 0;

    private ContService() {
        this.conturiDupaIban = new HashMap<>();
        this.conturiDupaClient = new HashMap<>();
        this.carduri = new HashMap<>();
        this.istoricTranzactii = new ArrayList<>();
    }

    private static class Holder {
        private static final ContService INSTANCE = new ContService();
    }

    public static ContService getInstance() {
        return Holder.INSTANCE;
    }

    public void deschidereContCurent(String iban, double fonduriInitiale, Client client) {
        deschidereCont(client.getCnp(), () -> new ContCurent(fonduriInitiale, iban, client.getId()));
    }

    public void deschidereContEconomii(String iban, double fonduriInitiale, double dobandaProcent, Client client) {
        deschidereCont(client.getCnp(), () -> new ContEconomii(fonduriInitiale, iban, client.getId(), dobandaProcent));
    }

    private <T extends ContBancar> void deschidereCont(String cnp, java.util.function.Supplier<T> factory) {
        T cont = factory.get();

        if (conturiDupaIban.containsKey(cont.getIban())) {
            System.out.println("Contul cu iban: " + cont.getIban() + " exista deja!");
            return;
        }

        conturiDupaIban.put(cont.getIban(), cont);

        conturiDupaClient.computeIfAbsent(cnp, k -> new ArrayList<>()).add(cont);

        System.out.println("Contul a fost creat cu succes!");
    }

    public void inchideCont(String iban) throws ContInexistentException {
        ContBancar c = gasesteContOrThrow(iban);

        c.setActiv(false);
    }

    public void depune(String iban, double suma) throws ContInexistentException {
        ContBancar c = gasesteContOrThrow(iban);
        c.depune(suma);

        Tranzactie t = new Tranzactie(suma, LocalDateTime.now(), null, iban, "Depunere numerar");
        istoricTranzactii.add(t);
    }

    public void retrage(String iban, double suma) throws ContInexistentException {
        ContBancar c = gasesteContOrThrow(iban);
        c.retrage(suma);

        Tranzactie t = new Tranzactie(suma, LocalDateTime.now(), null, iban, "Retragere numerar");
        istoricTranzactii.add(t);
    }

    public void transfer(String ibanGiving, String ibanReceivng, double suma) throws ContInexistentException {
        ContBancar contGiving = gasesteContOrThrow(ibanGiving);
        ContBancar contReceiving = gasesteContOrThrow(ibanReceivng);

        contGiving.retrage(suma);
        contReceiving.depune(suma);

        istoricTranzactii.add(new Tranzactie(suma, LocalDateTime.now(), ibanGiving, ibanReceivng, "Transfer"));
    }

    public void emiteCard(String cnpTitular, String iban, String pin) throws ContInexistentException {
        gasesteContOrThrow(iban);

        Card card = new Card(cnpTitular, genereazaNumarCard(), YearMonth.now().plusYears(4), genereazaCVV(), iban, pin);
        carduri.put(card.getNumar(), card);
        System.out.println("Un nou card a fost emis cu numarul: " + card.getNumar());
    }

    public void afiseazaConturiPentruClient(String cnp) {
        if (!conturiDupaClient.containsKey(cnp)) {
            System.out.println("Clientul cu cnp: " + cnp + " nu are conturi inregistrate!");
            return;
        }

        for (ContBancar cont : conturiDupaClient.get(cnp)) {
            System.out.println(cont);
        }
    }

    public void genereazaExtras(String iban, LocalDate dataCautare) throws ContInexistentException {
        gasesteContOrThrow(iban);

        ExtrasCont extras = new ExtrasCont(iban, dataCautare);

        istoricTranzactii.stream()
                .filter(t -> (iban.equals(t.getGiving()) || iban.equals(t.getReceiving())))
                .filter(t -> !t.getTimp().toLocalDate().isBefore(dataCautare))
                .forEach(extras::adaugaTranzactie);

        extras.afiseazaExtras();
    }

    public void blocheazaCard(String numar) {
        if (!carduri.containsKey(numar)) {
            System.out.println("Cardul cu numarul: " + numar + " nu exista!");
            return;
        }

        carduri.get(numar).setBlocat(false);
    }

    public void interogareSold(String iban) throws ContInexistentException {
        ContBancar c = gasesteContOrThrow(iban);
        System.out.println("In contul cu iban: " + iban + " are un sold de: " + c.getFonduri());
    }

    private ContBancar gasesteContOrThrow(String iban) throws ContInexistentException {
        ContBancar c =  conturiDupaIban.get(iban);

        if (c == null) {
            throw new ContInexistentException(iban);
        }

        return c;
    }

    private String genereazaNumarCard() {
        return String.format("4000 0000 0000 %04d", contorCard++);
    }
    private static String genereazaCVV() {
        return String.format("%03d", new java.util.Random().nextInt(1000));
    }
}
