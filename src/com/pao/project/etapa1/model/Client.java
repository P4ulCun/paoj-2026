package com.pao.project.etapa1.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Client {
    private static int cntId = 0;

    private final int id;
    private String nume;
    private String prenume;
    private final String cnp;

    public Client(String nume, String prenume, String cnp) {
        this.id = ++cntId;
        this.nume = nume;
        this.prenume = prenume;
        this.cnp = cnp;
    }

    public int getId() { return id; }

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
        return nume + prenume;
    }

    @Override
    public String toString() {
        return "Client{" +
                "nume='" + nume + '\'' +
                ", prenume='" + prenume + '\'' +
                ", cnp='" + cnp + '\'' +
                '}';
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
