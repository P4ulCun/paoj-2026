package com.pao.project.etapa2.model;

import java.util.Objects;

public class Client {
    private int id;
    private String nume;
    private String prenume;
    private final String cnp;

    /** Constructor pentru clienti noi (inainte de persistare in DB). */
    public Client(String nume, String prenume, String cnp) {
        this.id = 0;
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
    }

    /** Constructor pentru clienti incarcati din baza de date. */
    public Client(int id, String nume, String prenume, String cnp) {
        this.id = id;
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getCnp() {
        return cnp;
    }

    public String getNumeComplet() {
        return nume + " " + prenume;
    }

    @Override
    public String toString() {
        return "Client{nume='" + nume + "', prenume='" + prenume + "', cnp='" + cnp + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(cnp, client.cnp);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cnp);
    }
}
