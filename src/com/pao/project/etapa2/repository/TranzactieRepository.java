package com.pao.project.etapa2.repository;

import com.pao.project.etapa2.model.Tranzactie;
import com.pao.project.etapa2.util.DatabaseConnection;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TranzactieRepository implements Repository<Tranzactie, Integer> {
    private final Connection connection;

    public TranzactieRepository() throws IOException, SQLException {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void save(Tranzactie entity) throws SQLException {
        String sql = "INSERT INTO tranzactii (suma, timp, giving, receiving, tip_tranzactie) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, entity.getSuma());
            ps.setString(2, entity.getTimp().toString());
            if (entity.getGiving() != null) {
                ps.setString(3, entity.getGiving());
            } else {
                ps.setNull(3, Types.VARCHAR);
            }
            if (entity.getReceiving() != null) {
                ps.setString(4, entity.getReceiving());
            } else {
                ps.setNull(4, Types.VARCHAR);
            }
            ps.setString(5, entity.getTipTranzactie());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    entity.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Optional<Tranzactie> findById(Integer id) throws SQLException {
        String sql = "SELECT id, suma, timp, giving, receiving, tip_tranzactie FROM tranzactii WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Tranzactie> findAll() throws SQLException {
        List<Tranzactie> result = new ArrayList<>();
        String sql = "SELECT id, suma, timp, giving, receiving, tip_tranzactie FROM tranzactii ORDER BY id";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public void update(Tranzactie entity) throws SQLException {
        String sql = "UPDATE tranzactii SET suma = ?, timp = ?, giving = ?, receiving = ?, tip_tranzactie = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, entity.getSuma());
            ps.setString(2, entity.getTimp().toString());
            if (entity.getGiving() != null) {
                ps.setString(3, entity.getGiving());
            } else {
                ps.setNull(3, Types.VARCHAR);
            }
            if (entity.getReceiving() != null) {
                ps.setString(4, entity.getReceiving());
            } else {
                ps.setNull(4, Types.VARCHAR);
            }
            ps.setString(5, entity.getTipTranzactie());
            ps.setInt(6, entity.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(Integer id) throws SQLException {
        String sql = "DELETE FROM tranzactii WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

//    JOIN Query 3: tranzactiile unui client identificat prin CNP.

    public List<Tranzactie> findTransactionsDetailedByClientCnp(String cnp) throws SQLException {
        List<Tranzactie> result = new ArrayList<>();
        String sql = "SELECT DISTINCT t.id, t.suma, t.timp, t.giving, t.receiving, t.tip_tranzactie " +
                "FROM tranzactii t " +
                "LEFT JOIN conturi c_give ON t.giving = c_give.iban " +
                "LEFT JOIN conturi c_recv ON t.receiving = c_recv.iban " +
                "LEFT JOIN clienti cl_give ON c_give.id_client = cl_give.id " +
                "LEFT JOIN clienti cl_recv ON c_recv.id_client = cl_recv.id " +
                "WHERE cl_give.cnp = ? OR cl_recv.cnp = ? " +
                "ORDER BY t.timp";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, cnp);
            ps.setString(2, cnp);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    public List<Tranzactie> findByIban(String iban) throws SQLException {
        List<Tranzactie> result = new ArrayList<>();
        String sql = "SELECT id, suma, timp, giving, receiving, tip_tranzactie FROM tranzactii WHERE giving = ? OR receiving = ? ORDER BY timp";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, iban);
            ps.setString(2, iban);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    private Tranzactie mapRow(ResultSet rs) throws SQLException {
        return new Tranzactie(
                rs.getInt("id"),
                rs.getDouble("suma"),
                LocalDateTime.parse(rs.getString("timp")),
                rs.getString("giving"),
                rs.getString("receiving"),
                rs.getString("tip_tranzactie")
        );
    }
}
