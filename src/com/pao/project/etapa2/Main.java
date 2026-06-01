package com.pao.project.etapa2;

import com.pao.project.etapa2.exception.ContInexistentException;
import com.pao.project.etapa2.exception.FonduriInsuficienteException;
import com.pao.project.etapa2.model.Client;
import com.pao.project.etapa2.service.ClientService;
import com.pao.project.etapa2.service.ContService;
import com.pao.project.etapa2.util.DatabaseConnection;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static void initializeDatabase(Connection conn) throws IOException, SQLException {
        String schemaSql;
        try (var is = DatabaseConnection.class.getClassLoader().getResourceAsStream("schema.sql")) {
            schemaSql = new String(is.readAllBytes());
        }

        String cleanSql = schemaSql.replaceAll("--.*", "");
        String[] statements = cleanSql.split(";");

        try (Statement stmt = conn.createStatement()) {
            for (String sql : statements) {
                String trimmedSql = sql.trim();
                if (!trimmedSql.isEmpty()) {
                    try {
                        stmt.executeUpdate(trimmedSql);
                    } catch (SQLException e) {
                        System.err.println("Eroare la executia comenzii: " + trimmedSql);
                        System.err.println("Motiv: " + e.getMessage());
                    }
                }
            }
        }
        System.out.println("Procesul de initializare a schemei s-a terminat.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            initializeDatabase(conn);

            ClientService clientService = ClientService.getInstance();
            ContService contService = ContService.getInstance();

            boolean ruleaza = true;

            while (ruleaza) {
                System.out.println("\n=== MENIU BANCA (Etapa II) ===");
                System.out.println("1.  Adauga un client nou");
                System.out.println("2.  Deschide un cont bancar");
                System.out.println("3.  Emite un card");
                System.out.println("4.  Efectueaza o depunere");
                System.out.println("5.  Efectueaza o retragere");
                System.out.println("6.  Transfera bani");
                System.out.println("7.  Afiseaza toate conturile unui client");
                System.out.println("8.  Genereaza extras de cont");
                System.out.println("9.  Blocheaza un card");
                System.out.println("10. Listeaza toti clientii");
                System.out.println("11. Interogare sold");
                System.out.println("--- Rapoarte JOIN ---");
                System.out.println("12. Raport carduri detaliat (JOIN 3 tabele)");
                System.out.println("13. Tranzactii per client (JOIN 3 tabele)");
                System.out.println("0.  Iesire");
                System.out.print("Alege o actiune: ");

                int optiune;
                try {
                    optiune = scanner.nextInt();
                } catch (Exception e) {
                    System.out.println("Introdu un numar valid!");
                    scanner.nextLine();
                    continue;
                }
                scanner.nextLine();

                switch (optiune) {
                    case 1 -> {
                        System.out.print("CNP: ");
                        String cnp = scanner.nextLine();
                        System.out.print("Nume: ");
                        String nume = scanner.nextLine();
                        System.out.print("Prenume: ");
                        String prenume = scanner.nextLine();
                        clientService.adaugaClient(nume, prenume, cnp);
                    }
                    case 2 -> {
                        System.out.print("CNP Client: ");
                        String cnpClient = scanner.nextLine();
                        Client client = clientService.cautaClient(cnpClient);
                        if (client != null) {
                            System.out.print("IBAN Nou: ");
                            String iban = scanner.nextLine();
                            System.out.print("Fonduri initiale: ");
                            double fonduri = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Tip (1-Curent, 2-Economii): ");
                            int tip = scanner.nextInt();
                            scanner.nextLine();
                            if (tip == 1) {
                                contService.deschidereContCurent(iban, fonduri, client);
                            } else {
                                System.out.print("Dobanda (%): ");
                                double dobanda = scanner.nextDouble();
                                scanner.nextLine();
                                contService.deschidereContEconomii(iban, fonduri, dobanda / 100, client);
                            }
                        } else {
                            System.out.println("Clientul nu a fost gasit.");
                        }
                    }
                    case 3 -> {
                        System.out.print("CNP Client: ");
                        String cnpC = scanner.nextLine();
                        System.out.print("IBAN Cont: ");
                        String ibanCard = scanner.nextLine();
                        System.out.print("Pin Card: ");
                        String pin = scanner.nextLine();
                        try {
                            contService.emiteCard(cnpC, ibanCard, pin);
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 4 -> {
                        System.out.print("IBAN: ");
                        String ibanDep = scanner.nextLine();
                        System.out.print("Suma: ");
                        double sumaDep = scanner.nextDouble();
                        scanner.nextLine();
                        try {
                            contService.depune(ibanDep, sumaDep);
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 5 -> {
                        System.out.print("IBAN: ");
                        String ibanRet = scanner.nextLine();
                        System.out.print("Suma: ");
                        double sumaRet = scanner.nextDouble();
                        scanner.nextLine();
                        try {
                            contService.retrage(ibanRet, sumaRet);
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        } catch (FonduriInsuficienteException e) {
                            System.out.println("Eroare la retragere: " + e.getMessage());
                        }
                    }
                    case 6 -> {
                        System.out.print("IBAN Sursa: ");
                        String sursa = scanner.nextLine();
                        System.out.print("IBAN Destinatie: ");
                        String dest = scanner.nextLine();
                        System.out.print("Suma: ");
                        double sumaTrans = scanner.nextDouble();
                        scanner.nextLine();
                        try {
                            contService.transfer(sursa, dest, sumaTrans);
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        } catch (FonduriInsuficienteException e) {
                            System.out.println("Eroare la transfer: " + e.getMessage());
                        }
                    }
                    case 7 -> {
                        System.out.print("CNP Client: ");
                        contService.afiseazaConturiPentruClient(scanner.nextLine());
                    }
                    case 8 -> {
                        System.out.print("IBAN pentru extras: ");
                        String ibanExtras = scanner.nextLine();
                        System.out.print("Data de start (yyyy-MM-dd): ");
                        String dataCautare = scanner.nextLine();
                        try {
                            contService.genereazaExtras(ibanExtras, LocalDate.parse(dataCautare));
                        } catch (DateTimeParseException e) {
                            System.out.println("Format data invalid! Foloseste yyyy-MM-dd (ex: 2024-01-15)");
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 9 -> {
                        System.out.print("Numar Card: ");
                        contService.blocheazaCard(scanner.nextLine());
                    }
                    case 10 -> clientService.afiseazaTotiClientii();
                    case 11 -> {
                        System.out.print("IBAN cont: ");
                        String ibanSold = scanner.nextLine();
                        try {
                            contService.interogareSold(ibanSold);
                        } catch (ContInexistentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 12 -> contService.afiseazaRaportCarduri();
                    case 13 -> {
                        System.out.print("CNP Client: ");
                        contService.afiseazaTranzactiiClient(scanner.nextLine());
                    }
                    case 0 -> {
                        ruleaza = false;
                        System.out.println("La revedere!");
                    }
                    default -> System.out.println("Optiune invalida!");
                }
            }
            scanner.close();

        } catch (IOException | SQLException e) {
            System.err.println("Eroare fatala la initializarea aplicatiei: " + e.getMessage());
        }
    }
}
