package com.pao.laboratory06.exercise3;

import com.pao.laboratory06.exercise3.interfaces.*;
import com.pao.laboratory06.exercise3.models.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Sortare array de Ingineri ---");
        Inginer i1 = new Inginer("n1", "p1", "0734567891", 5000, 1500);
        Inginer i2 = new Inginer("n2", "p2", "0712345678", 7600, 2000);
        Inginer i3 = new Inginer("n3", "p3", "0789125637", 4300, 3000);

        Inginer[] ingineri = {i1, i2, i3};

        // Sortare naturală (alfabetic după nume)
        Arrays.sort(ingineri);
        System.out.println("Sortare naturală (alfabetic):");
        for (Inginer i : ingineri) System.out.println(i);

        // Sortare folosind Comparator (descrescător după salariu)
        Arrays.sort(ingineri, new ComparatorInginerSalariu());
        System.out.println("\nSortare după salariu (descrescător):");
        for (Inginer i : ingineri) System.out.println(i);


        System.out.println("\n--- Acces prin referință PlataOnline ---");
        PlataOnline plataSimpla = i1; // Polimorfism
        plataSimpla.autentificare("admin", "parola123");
        System.out.println("Sold disponibil: " + plataSimpla.consultareSold());
        plataSimpla.efectuarePlata(500);


        System.out.println("\n--- Acces prin referință PlataOnlineSMS ---");
        PersoanaJuridica pjCuTelefon = new PersoanaJuridica("TechSRL", "Rep", "0722222222", 10000);
        PersoanaJuridica pjFaraTelefon = new PersoanaJuridica("FantomSRL", "Rep", "", 5000);

        PlataOnlineSMS plataSMS = pjCuTelefon;
        plataSMS.autentificare("tech_admin", "securepass");

        // Trimitere SMS validă
        plataSMS.trimiteSMS("Plata dumneavoastră a fost procesată.");

        // Trimitere mesaj invalid (gol/null)
        plataSMS.trimiteSMS("");

        // Trimitere SMS pentru entitate fără telefon
        PlataOnlineSMS plataSMSFaraTel = pjFaraTelefon;
        plataSMSFaraTel.trimiteSMS("Alertă securitate!");

        System.out.println("\nMesaje salvate pentru TechSRL:");
        for (String msg : pjCuTelefon.getSmsTrimise()) {
            System.out.println(" - " + msg);
        }

        System.out.println("\n--- Utilizare Constante Financiare ---");
        System.out.println("Valoarea TVA-ului curent este: " + (ConstanteFinanciare.TVA.getValoare() * 100) + "%");

        System.out.println("\n--- Demonstrare tratare erori / Edge Cases ---");

        // Cazul 1: Apelare trimiteSMS pe entitate fără capabilitate (Inginer)
        try {
            plataSimpla.trimiteSMS("Test SMS Inginer");
        } catch (UnsupportedOperationException e) {
            System.out.println("Excepție prinsă (Lipsă capabilitate SMS): " + e.getMessage());
        }

        // Cazul 2: Autentificare cu user invalid
        try {
            plataSimpla.autentificare("", "parola123");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepție prinsă (Autentificare invalidă): " + e.getMessage());
        }

        // Cazul 3: Plată cu sumă negativă
        try {
            plataSimpla.efectuarePlata(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepție prinsă (Sumă invalidă): " + e.getMessage());
        }
    }
}
