package dao;

import db.Db;
import model.Repartidor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class RepartidorDAO {

    // ==============================
    // SQL
    // ==============================

    private static final String INSERT_SQL =
            "INSERT INTO repartidor (id, nombre, email, telefono, zona_reparto) VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID_SQL =
            "SELECT id, nombre, email, telefono, zona_reparto FROM repartidor WHERE id = ?";

    private static final String SELECT_ALL_SQL =
            "SELECT id, nombre, email, telefono, zona_reparto FROM repartidor ORDER BY id";

    private static final String DELETE_SQL =
            "DELETE FROM repartidor WHERE id = ?";

    private static final String DELETE_ALL_SQL =
            "DELETE FROM repartidor";

    // ==============================
    // CRUD BÁSICO
    // ==============================

    public void insert(Repartidor r) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, r.getId());
            ps.setString(2, r.getNombre());
            ps.setString(3, r.getEmail());
            ps.setString(4, r.getTelefono());
            ps.setString(5, r.getZonaReparto());

            ps.executeUpdate();
        }
    }

    public Repartidor findById(int id) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        }
    }

    public List<Repartidor> findAll() throws SQLException {
        List<Repartidor> out = new ArrayList<>();

        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                out.add(mapRow(rs));
            }
        }

        return out;
    }

    public void delete(int id) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public void deleteAll() throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_ALL_SQL)) {

            ps.executeUpdate();
        }
    }

    // ==============================
    // MAPEADOR
    // ==============================

    private Repartidor mapRow(ResultSet rs) throws SQLException {
        return new Repartidor(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getString("telefono"),
                rs.getString("zona_reparto")
        );
    }
}
