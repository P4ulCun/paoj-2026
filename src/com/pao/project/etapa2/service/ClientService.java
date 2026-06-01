package com.pao.project.etapa2.service;

import com.pao.project.etapa2.model.Client;
import com.pao.project.etapa2.repository.ClientRepository;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ClientService {
    private static ClientService instance;

    private final ClientRepository clientRepo;
    private final AuditService auditService;

    private ClientService() throws IOException, SQLException {
        this.clientRepo = new ClientRepository();
        this.auditService = AuditService.getInstance();
    }

    public static synchronized ClientService getInstance() throws IOException, SQLException {
        if (instance == null) {
            instance = new ClientService();
        }
        return instance;
    }

    public void adaugaClient(String nume, String prenume, String cnp) {
        try {
            Optional<Client> existent = clientRepo.findByCnp(cnp);
            if (existent.isPresent()) {
                System.out.println("Clientul cu cnp: " + cnp + " exista deja!");
                return;
            }
            Client client = new Client(nume, prenume, cnp);
            clientRepo.save(client);
            System.out.println("Clientul cu cnp: " + cnp + " adaugat cu succes! (ID: " + client.getId() + ")");
            auditService.log("adauga_client");
        } catch (SQLException e) {
            System.out.println("Eroare la adaugarea clientului: " + e.getMessage());
        }
    }

    public Client cautaClient(String cnp) {
        try {
            return clientRepo.findByCnp(cnp).orElse(null);
        } catch (SQLException e) {
            System.out.println("Eroare la cautarea clientului: " + e.getMessage());
            return null;
        }
    }

    public void afiseazaTotiClientii() {
        try {
            List<Client> clienti = clientRepo.findAll();
            if (clienti.isEmpty()) {
                System.out.println("Nu exista clienti inregistrati.");
            } else {
                for (Client c : clienti) {
                    System.out.println(c);
                }
            }
            auditService.log("listeaza_clienti");
        } catch (SQLException e) {
            System.out.println("Eroare la listarea clientilor: " + e.getMessage());
        }
    }
}
