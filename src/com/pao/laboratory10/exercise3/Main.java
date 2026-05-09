package com.pao.laboratory10.exercise3;

import com.pao.laboratory10.exercise1.TipTranzactie;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Vezi Readme.md pentru cerințe

        List<Tranzactie> tranzactii = Arrays.asList(
                new Tranzactie(1, 1500.00, "2023-01-10", TipTranzactie.CREDIT, "RO11INGB0000"),
                new Tranzactie(2, 250.50, "2023-01-15", TipTranzactie.DEBIT, "RO11INGB0000"),
                new Tranzactie(3, 400.00, "2023-01-20", TipTranzactie.DEBIT, "RO22BTRL0000"),
                new Tranzactie(4, 3000.00, "2023-02-05", TipTranzactie.CREDIT, "RO33BRD00000"),
                new Tranzactie(5, 120.00, "2023-02-12", TipTranzactie.DEBIT, "RO11INGB0000"),
                new Tranzactie(6, 850.75, "2023-02-28", TipTranzactie.DEBIT, "RO44BCR00000"),
                new Tranzactie(7, 4500.00, "2023-03-01", TipTranzactie.CREDIT, "RO22BTRL0000"),
                new Tranzactie(8, 100.00, "2023-03-05", TipTranzactie.DEBIT, "RO33BRD00000"),
                new Tranzactie(9, 60.00, "2023-03-10", TipTranzactie.DEBIT, "RO11INGB0000"),
                new Tranzactie(10, 2000.00, "2023-03-15", TipTranzactie.CREDIT, "RO44BCR00000")
        );

        System.out.println("--- 1. TRANZACTII CREDIT ---");
        tranzactii.stream()
                .filter(t -> t.getTip() == TipTranzactie.CREDIT)
                .forEach(System.out::println);

        System.out.println("\n--- 2. TOTAL PROCESAT ---");
        double totalProcesat = tranzactii.stream()
                .mapToDouble(Tranzactie::getSuma)
                .sum();
        System.out.printf(Locale.US, "Total procesat: %.2f RON\n", totalProcesat);

        System.out.println("\n--- 3. SUMA PER LUNA ---");
        Map<String, Double> sumaPerLuna = tranzactii.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getData().substring(0, 7),
                        TreeMap::new, // Folosim TreeMap pentru a le menține sortate cronologic
                        Collectors.summingDouble(Tranzactie::getSuma)
                ));
        sumaPerLuna.forEach((luna, suma) ->
                System.out.printf(Locale.US, "%s: %.2f RON\n", luna, suma));

        System.out.println("\n--- 4. TOP 3 TRANZACTII ---");
        tranzactii.stream()
                .sorted(Comparator.comparingDouble(Tranzactie::getSuma).reversed())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("\n--- 5. CONTURI SURSA UNICE ---");
        List<String> conturiUnice = tranzactii.stream()
                .map(Tranzactie::getContSursa)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Conturi sursa unice: " + conturiUnice);

        System.out.println("\n--- 6. SUMA MEDIE ---");
        OptionalDouble media = tranzactii.stream()
                .mapToDouble(Tranzactie::getSuma)
                .average();
        System.out.printf(Locale.US, "Suma medie: %.2f RON\n", media.orElse(0.0));

        System.out.println("\n--- 7. EXTRASE DE CONT LUNARE ---");
        Map<String, List<Tranzactie>> extrase = tranzactii.stream()
                .collect(Collectors.groupingBy(
                        t -> t.getData().substring(0, 7),
                        TreeMap::new,
                        Collectors.toList()
                ));

        extrase.forEach((luna, listaTranzactii) -> {
            double totalLuna = listaTranzactii.stream().mapToDouble(Tranzactie::getSuma).sum();
            System.out.printf(Locale.US, "EXTRAS DE CONT - %s: %d tranzactii, total: %.2f RON\n",
                    luna, listaTranzactii.size(), totalLuna);
        });
    }
}
