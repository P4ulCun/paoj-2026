package com.pao.project.etapa2.repository;

import com.pao.project.etapa2.model.Card;
import com.pao.project.etapa2.util.DatabaseConnection;

import java.io.IOException;
import java.sql.*;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CardRepository implements Repository<Card, String> {
    private final Connection connection;

    public CardRepository() throws IOException, SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void save(Card entity) throws SQLException {
        String sql = "INSERT INTO carduri (numar, cnp_titular, data_exp, security_code, iban, pin, este_blocat) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getNumar());
            ps.setString(2, entity.getCnpTitular());
            ps.setString(3, entity.getDataExp().toString());
            ps.setString(4, entity.getSecurityCode());
            ps.setString(5, entity.getIban());
            ps.setString(6, entity.getPin());
            ps.setInt(7, entity.esteBlocat() ? 1 : 0);
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Card> findById(String numar) throws SQLException {
        String sql = "SELECT numar, cnp_titular, data_exp, security_code, iban, pin, este_blocat FROM carduri WHERE numar = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, numar);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Card> findAll() throws SQLException {
        List<Card> result = new ArrayList<>();
        String sql = "SELECT numar, cnp_titular, data_exp, security_code, iban, pin, este_blocat FROM carduri ORDER BY numar";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public void update(Card entity) throws SQLException {
        String sql = "UPDATE carduri SET pin = ?, este_blocat = ? WHERE numar = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, entity.getPin());
            ps.setInt(2, entity.esteBlocat() ? 1 : 0);
            ps.setString(3, entity.getNumar());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(String numar) throws SQLException {
        String sql = "DELETE FROM carduri WHERE numar = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, numar);
            ps.executeUpdate();
        }
    }

//    JOIN Query 2: carduri cu detalii cont si client (sold, nume titular).

    public List<String> findCarduriDetailedReport() throws SQLException {
        List<String> result = new ArrayList<>();
        String sql = "SELECT cd.numar, cd.cnp_titular, cd.data_exp, cd.este_blocat, " +
                "c.iban, c.fonduri, c.tip_cont, cl.nume, cl.prenume " +
                "FROM carduri cd " +
                "JOIN conturi c ON cd.iban = c.iban " +
                "JOIN clienti cl ON c.id_client = cl.id " +
                "ORDER BY cl.nume, cl.prenume";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(String.format(
                        "Card: %s | Titular: %s %s | Cont: %s (%s) | Sold: %.2f | Blocat: %s",
                        rs.getString("numar"),
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("iban"),
                        rs.getString("tip_cont"),
                        rs.getDouble("fonduri"),
                        rs.getInt("este_blocat") == 1 ? "DA" : "NU"
                ));
            }
        }
        return result;
    }

    private Card mapRow(ResultSet rs) throws SQLException {
        return new Card(
                rs.getString("cnp_titular"),
                rs.getString("numar"),
                YearMonth.parse(rs.getString("data_exp")),
                rs.getString("security_code"),
                rs.getString("iban"),
                rs.getString("pin"),
                rs.getInt("este_blocat") == 1
        );
    }
}
