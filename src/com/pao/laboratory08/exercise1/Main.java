package com.pao.laboratory08.exercise1;

import java.io.*;
import java.util.*;

public class Main {
    // Calea către fișierul cu date — relativă la rădăcina proiectului
    private static final String FILE_PATH = "src/com/pao/laboratory08/tests/studenti.txt";

    public static void main(String[] args) throws Exception {
        // TODO: Implementează conform Readme.md
        //
        // 1. Citește studenții din FILE_PATH cu BufferedReader
        // 2. Citește comanda din stdin: PRINT, SHALLOW <nume> sau DEEP <nume>
        // 3. Execută comanda:
        //    - PRINT → afișează toți studenții
        //    - SHALLOW <nume> → shallow clone + modifică orașul clonei la "MODIFICAT" + afișează
        //    - DEEP <nume> → deep clone + modifică orașul clonei la "MODIFICAT" + afișează

//        System.out.println("TODO: implementează exercițiul 1");

        List<Student> studenti = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String nume = parts[0].trim();
                    int varsta = Integer.parseInt(parts[1].trim());
                    String oras = parts[2].trim();
                    String strada = parts[3].trim();

                    Adresa adresa = new Adresa(oras, strada);
                    Student student = new Student(nume, varsta, adresa);
                    studenti.add(student);
                }
            }
        }

        Scanner scanner = new Scanner(System.in);
//        if (!scanner.hasNextLine()) {
//            return;
//        }

        String comandaCompleta = scanner.nextLine().trim();
        String[] parts = comandaCompleta.split(" ", 2);
        String tipComanda = parts[0];

        if (tipComanda.equals("PRINT")) {
            for (Student s : studenti) {
                System.out.println(s);
            }
        } else if (tipComanda.equals("SHALLOW") || tipComanda.equals("DEEP")) {
            if (parts.length < 2) {
                System.out.println("Lipseste numele studentului!");
                return;
            }

            String numeCautat = parts[1];
            Student studentGasit = null;

            for (Student s : studenti) {
                if (s.getNume().equals(numeCautat)) {
                    studentGasit = s;
                    break;
                }
            }

            if (studentGasit != null) {
                Student clona;

                if (tipComanda.equals("SHALLOW")) {
                    clona = studentGasit.shallowClone();
                } else {
                    clona = studentGasit.deepClone();
                }

                clona.getAdresa().setOras("MODIFICAT");

                System.out.println("Original: " + studentGasit);
                System.out.println("Clona: " + clona);
            } else {
                System.out.println("Studentul cu numele " + numeCautat + " nu a fost găsit.");
            }
        } else {
            System.out.println("Comandă necunoscută.");
        }

        scanner.close();
    }
}
