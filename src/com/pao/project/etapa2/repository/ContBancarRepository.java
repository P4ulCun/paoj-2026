package com.pao.project.etapa2.repository;

import com.pao.project.etapa2.model.*;
import com.pao.project.etapa2.util.DatabaseConnection;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContBancarRepository implements Repository<ContBancar, String> {
    private final Connection connection;

    public ContBancarRepository() throws IOException, SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void save(ContBancar entity) throws SQLException {
        String sql = "INSERT INTO conturi (iban, fonduri, id_client, este_activ, tip_cont, dobanda_procent) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getIban());
            ps.setDouble(2, entity.getFonduri());
            ps.setInt(3, entity.getIdClient());
            ps.setInt(4, entity.esteActiv() ? 1 : 0);
            if (entity instanceof ContEconomii economii) {
                ps.setString(5, "ECONOMII");
                ps.setDouble(6, economii.getDobandaProcent());
            } else {
                ps.setString(5, "CURENT");
                ps.setNull(6, Types.REAL);
            }
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<ContBancar> findById(String iban) throws SQLException {
        String sql = "SELECT iban, fonduri, id_client, este_activ, tip_cont, dobanda_procent FROM conturi WHERE iban = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, iban);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<ContBancar> findAll() throws SQLException {
        List<ContBancar> result = new ArrayList<>();
        String sql = "SELECT iban, fonduri, id_client, este_activ, tip_cont, dobanda_procent FROM conturi ORDER BY iban";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public void update(ContBancar entity) throws SQLException {
        String sql = "UPDATE conturi SET fonduri = ?, este_activ = ?, dobanda_procent = ? WHERE iban = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, entity.getFonduri());
            ps.setInt(2, entity.esteActiv() ? 1 : 0);
            if (entity instanceof ContEconomii economii) {
                ps.setDouble(3, economii.getDobandaProcent());
            } else {
                ps.setNull(3, Types.REAL);
            }
            ps.setString(4, entity.getIban());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(String iban) throws SQLException {
        String sql = "DELETE FROM conturi WHERE iban = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, iban);
            ps.executeUpdate();
        }
    }

//    JOIN Query 1: toate conturile unui client identificat prin CNP.

    public List<ContBancar> findConturiDetailedByClientCnp(String cnp) throws SQLException {
        List<ContBancar> result = new ArrayList<>();
        String sql = "SELECT c.iban, c.fonduri, c.id_client, c.este_activ, c.tip_cont, c.dobanda_procent " +
                "FROM conturi c " +
                "JOIN clienti cl ON c.id_client = cl.id " +
                "WHERE cl.cnp = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, cnp);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    private ContBancar mapRow(ResultSet rs) throws SQLException {
        String tipCont = rs.getString("tip_cont");
        String iban = rs.getString("iban");
        double fonduri = rs.getDouble("fonduri");
        int idClient = rs.getInt("id_client");
        boolean esteActiv = rs.getInt("este_activ") == 1;

        ContBancar cont;
        if ("ECONOMII".equals(tipCont)) {
            cont = new ContEconomii(fonduri, iban, idClient, rs.getDouble("dobanda_procent"));
        } else {
            cont = new ContCurent(fonduri, iban, idClient);
        }
        cont.setActiv(esteActiv);
        return cont;
    }
}
