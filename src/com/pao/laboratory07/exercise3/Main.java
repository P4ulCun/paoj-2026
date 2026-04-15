package com.pao.laboratory07.exercise3;

import com.pao.laboratory07.exercise3.models.*;

import java.util.*;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        List<Comanda> comenzi = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            String tip = scanner.next();
            switch (tip) {
                case "STANDARD" -> {
                    String nume = scanner.next();
                    double pret = scanner.nextDouble();
                    String client = scanner.next();
                    comenzi.add(new ComandaStandard(nume, client, pret));
                }
                case "DISCOUNTED" -> {
                    String nume = scanner.next();
                    double pret = scanner.nextDouble();
                    int discount = scanner.nextInt();
                    String client = scanner.next();
                    comenzi.add(new ComandaRedusa(nume, client, pret, discount));
                }
                case "GIFT" -> {
                    String nume = scanner.next();
                    String client = scanner.next();
                    comenzi.add(new ComandaGratuita(nume, client));
                }
            }
        }

        comenzi.forEach(c -> System.out.println(c.descriere()));

        System.out.println();
        
        while (scanner.hasNext()) {
            String actiune = scanner.next();

            switch (actiune) {
                case "STATS" -> {
                    System.out.println("--- STATS ---");

                    Map<Class<?>, Double> medii = comenzi.stream()
                            .collect(Collectors.groupingBy(
                                    Object::getClass,
                                    Collectors.averagingDouble(Comanda::pretFinal)
                            ));

                    System.out.printf("STANDARD: medie = %.2f lei\n",
                            medii.getOrDefault(ComandaStandard.class, 0.0));
                    System.out.printf("DISCOUNTED: medie = %.2f lei\n",
                            medii.getOrDefault(ComandaRedusa.class, 0.0));
                    System.out.printf("GIFT: medie = %.2f lei\n",
                            medii.getOrDefault(ComandaGratuita.class, 0.0));
                    System.out.println();
                }

                case "FILTER" -> {
                    double threshold = scanner.nextDouble();
                    System.out.printf("--- FILTER (>= %.2f) ---\n", threshold);
                    comenzi.stream()
                            .filter(c -> c.pretFinal() >= threshold)
                            .forEach(c -> System.out.println(c.descriereAlt()));
                    System.out.println();
                }

                case "SORT" -> {
                    System.out.println("--- SORT (by client, then by pret) ---");
                    comenzi.stream()
                            .sorted(Comparator.comparing(Comanda::getClient)
                                    .thenComparing(Comanda::pretFinal))
                            .forEach(c -> System.out.println(c.descriereAlt()));
                    System.out.println();
                }

                case "SPECIAL" -> {
                    System.out.println("--- SPECIAL (discount > 15%) ---");
                    comenzi.stream()
                            .filter(c -> c instanceof ComandaRedusa r && r.getDiscountProcent() > 15)
                            .forEach(c -> System.out.println(c.descriereAlt()));
                    System.out.println();
                }

                case "QUIT" -> {
                    return;
                }

                default -> System.out.println("Comandă necunoscută.");
            }
        }

        scanner.close();
    }
}
