package com.pao.project.etapa1.service;

import com.pao.project.etapa1.model.Client;

import java.util.*;

public class ClientService {
    private static ClientService instance;

    private Map<String, Client> clienti;

    private ClientService() {
        this.clienti = new HashMap<>();
    }

    public static ClientService getInstance() {
        if (instance == null) {
            instance = new ClientService();
        }

        return instance;
    }

    public void adaugaClient(String nume, String prenume, String cnp) {
        if (clienti.containsKey(cnp)) {
            System.out.println("Clientul cu cnp: " + cnp + " exista deja!");
            return;
        }

        clienti.put(cnp, new Client(nume, prenume, cnp));
        System.out.println("Clientul cu cnp: " + cnp + " adaugat cu succes!");
    }

    public Client cautaClient(String cnp) {
        return clienti.get(cnp);
    }

    public void afiseazaTotiClientii() {
        for (Client c : clienti.values()) {
            System.out.println(c);
        }
    }

    public void stergeClient(String cnp) {
        if (clienti.remove(cnp) != null) {
            System.out.println("Clientul cu cnp: " + cnp + " a fost sters.");
        } else {
            System.out.println("Clientul cu cnp: " + cnp + " nu a fost gasit pentru stergere!");
        }
    }
}
