package com.pao.project.etapa2.service;

import com.pao.project.etapa2.exception.ContInexistentException;
import com.pao.project.etapa2.exception.FonduriInsuficienteException;
import com.pao.project.etapa2.model.*;
import com.pao.project.etapa2.repository.*;
import com.pao.project.etapa2.util.DatabaseConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public class ContService {
    private static ContService instance;

    private final ContBancarRepository contRepo;
    private final CardRepository cardRepo;
    private final TranzactieRepository tranzactieRepo;
    private final AuditService auditService;
    private final Connection connection;

    private static int contorCard = 0;

    private ContService() throws IOException, SQLException {
        this.contRepo = new ContBancarRepository();
        this.cardRepo = new CardRepository();
        this.tranzactieRepo = new TranzactieRepository();
        this.auditService = AuditService.getInstance();
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public static synchronized ContService getInstance() throws IOException, SQLException {
        if (instance == null) {
            instance = new ContService();
        }
        return instance;
    }

    public void deschidereContCurent(String iban, double fonduriInitiale, Client client) {
        try {
            if (contRepo.findById(iban).isPresent()) {
                System.out.println("Contul cu iban: " + iban + " exista deja!");
                return;
            }
            ContCurent cont = new ContCurent(fonduriInitiale, iban, client.getId());
            contRepo.save(cont);
            System.out.println("Contul curent a fost creat cu succes! IBAN: " + iban);
            auditService.log("deschide_cont");
        } catch (SQLException e) {
            System.out.println("Eroare la crearea contului: " + e.getMessage());
        }
    }

    public void deschidereContEconomii(String iban, double fonduriInitiale, double dobandaProcent, Client client) {
        try {
            if (contRepo.findById(iban).isPresent()) {
                System.out.println("Contul cu iban: " + iban + " exista deja!");
                return;
            }
            ContEconomii cont = new ContEconomii(fonduriInitiale, iban, client.getId(), dobandaProcent);
            contRepo.save(cont);
            System.out.println("Contul de economii a fost creat cu succes! IBAN: " + iban);
            auditService.log("deschide_cont");
        } catch (SQLException e) {
            System.out.println("Eroare la crearea contului: " + e.getMessage());
        }
    }

    public void depune(String iban, double suma) throws ContInexistentException {
        try {
            ContBancar cont = gasesteContOrThrow(iban);
            cont.depune(suma);
            contRepo.update(cont);

            Tranzactie t = new Tranzactie(suma, LocalDateTime.now(), null, iban, "Depunere numerar");
            tranzactieRepo.save(t);
            auditService.log("depunere");
        } catch (SQLException e) {
            System.out.println("Eroare la depunere: " + e.getMessage());
        }
    }

    public void retrage(String iban, double suma) throws ContInexistentException, FonduriInsuficienteException {
        try {
            ContBancar cont = gasesteContOrThrow(iban);
            cont.retrage(suma);
            contRepo.update(cont);

            Tranzactie t = new Tranzactie(suma, LocalDateTime.now(), iban, null, "Retragere numerar");
            tranzactieRepo.save(t);
            auditService.log("retragere");
        } catch (SQLException e) {
            System.out.println("Eroare la retragere: " + e.getMessage());
        }
    }

    // Tranzactie JDBC explicita: setAutoCommit(false), commit/rollback.

    public void transfer(String ibanGiving, String ibanReceiving, double suma)
            throws ContInexistentException, FonduriInsuficienteException {
        try {
            connection.setAutoCommit(false);

            ContBancar contGiving = gasesteContOrThrow(ibanGiving);
            ContBancar contReceiving = gasesteContOrThrow(ibanReceiving);

            contGiving.retrage(suma);
            contRepo.update(contGiving);

            contReceiving.depune(suma);
            contRepo.update(contReceiving);

            Tranzactie t = new Tranzactie(suma, LocalDateTime.now(), ibanGiving, ibanReceiving, "Transfer");
            tranzactieRepo.save(t);

            connection.commit();
            auditService.log("transfer");
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                System.err.println("Eroare la rollback: " + ex.getMessage());
            }
            System.out.println("Eroare SQL la transfer: " + e.getMessage());
        } catch (FonduriInsuficienteException | ContInexistentException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                System.err.println("Eroare la rollback: " + ex.getMessage());
            }
            throw e;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Eroare la resetarea autocommit: " + e.getMessage());
            }
        }
    }

    public void emiteCard(String cnpTitular, String iban, String pin) throws ContInexistentException {
        try {
            gasesteContOrThrow(iban);
            Card card = new Card(cnpTitular, genereazaNumarCard(),
                    YearMonth.now().plusYears(4), genereazaCVV(), iban, pin);
            cardRepo.save(card);
            System.out.println("Un nou card a fost emis cu numarul: " + card.getNumar());
            auditService.log("emite_card");
        } catch (SQLException e) {
            System.out.println("Eroare la emiterea cardului: " + e.getMessage());
        }
    }

    public void blocheazaCard(String numar) {
        try {
            Optional<Card> cardOpt = cardRepo.findById(numar);
            if (cardOpt.isEmpty()) {
                System.out.println("Cardul cu numarul: " + numar + " nu exista!");
                return;
            }
            Card card = cardOpt.get();
            card.setBlocat(true);
            cardRepo.update(card);
            System.out.println("Cardul cu numarul: " + numar + " a fost blocat.");
            auditService.log("blocheaza_card");
        } catch (SQLException e) {
            System.out.println("Eroare la blocarea cardului: " + e.getMessage());
        }
    }

    public void afiseazaConturiPentruClient(String cnp) {
        try {
            List<ContBancar> conturi = contRepo.findConturiDetailedByClientCnp(cnp);
            if (conturi.isEmpty()) {
                System.out.println("Clientul cu cnp: " + cnp + " nu are conturi inregistrate!");
            } else {
                for (ContBancar cont : conturi) {
                    System.out.println(cont);
                }
            }
            auditService.log("afiseaza_conturi_client");
        } catch (SQLException e) {
            System.out.println("Eroare la afisarea conturilor: " + e.getMessage());
        }
    }

    public void genereazaExtras(String iban, LocalDate dataCautare) throws ContInexistentException {
        try {
            gasesteContOrThrow(iban);
            List<Tranzactie> tranzactii = tranzactieRepo.findByIban(iban);

            ExtrasCont extras = new ExtrasCont(iban, dataCautare);
            tranzactii.stream()
                    .filter(t -> !t.getTimp().toLocalDate().isBefore(dataCautare))
                    .forEach(extras::adaugaTranzactie);
            extras.afiseazaExtras();
            auditService.log("genereaza_extras");
        } catch (SQLException e) {
            System.out.println("Eroare la generarea extrasului: " + e.getMessage());
        }
    }

    public void interogareSold(String iban) throws ContInexistentException {
        try {
            ContBancar c = gasesteContOrThrow(iban);
            System.out.println("In contul cu iban: " + iban + " are un sold de: " + c.getFonduri());
            auditService.log("interogare_sold");
        } catch (SQLException e) {
            System.out.println("Eroare la interogarea soldului: " + e.getMessage());
        }
    }

    public void afiseazaRaportCarduri() {
        try {
            List<String> raport = cardRepo.findCarduriDetailedReport();
            if (raport.isEmpty()) {
                System.out.println("Nu exista carduri inregistrate.");
            } else {
                System.out.println("=== RAPORT CARDURI DETALIAT ===");
                for (String linie : raport) {
                    System.out.println(linie);
                }
            }
            auditService.log("raport_carduri");
        } catch (SQLException e) {
            System.out.println("Eroare la generarea raportului: " + e.getMessage());
        }
    }

    public void afiseazaTranzactiiClient(String cnp) {
        try {
            List<Tranzactie> tranzactii = tranzactieRepo.findTransactionsDetailedByClientCnp(cnp);
            if (tranzactii.isEmpty()) {
                System.out.println("Nu exista tranzactii pentru clientul cu CNP: " + cnp);
            } else {
                System.out.println("=== TRANZACTII CLIENT (CNP: " + cnp + ") ===");
                for (Tranzactie t : tranzactii) {
                    System.out.println(t);
                }
            }
            auditService.log("tranzactii_client");
        } catch (SQLException e) {
            System.out.println("Eroare la afisarea tranzactiilor: " + e.getMessage());
        }
    }

    private ContBancar gasesteContOrThrow(String iban) throws ContInexistentException, SQLException {
        Optional<ContBancar> contOpt = contRepo.findById(iban);
        if (contOpt.isEmpty()) {
            throw new ContInexistentException(iban);
        }
        return contOpt.get();
    }

    private String genereazaNumarCard() {
        return String.format("4000 0000 0000 %04d", contorCard++);
    }

    private static String genereazaCVV() {
        return String.format("%03d", new java.util.Random().nextInt(1000));
    }
}
