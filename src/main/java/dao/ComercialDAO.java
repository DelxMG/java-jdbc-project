package dao;

import db.Db;
import model.Comercial;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

public class ComercialDAO {

    // ==============================
    // SQL
    // ==============================

    private static final String INSERT_SQL =
            "INSERT INTO comercial (id, nombre, email, telefono, zona) VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID_SQL =
            "SELECT id, nombre, email, telefono, zona FROM comercial WHERE id = ?";

    private static final String SELECT_ALL_SQL =
            "SELECT id, nombre, email, telefono, zona FROM comercial ORDER BY id";

    private static final String DELETE_SQL =
            "DELETE FROM comercial WHERE id = ?";

    private static final String DELETE_ALL_SQL =
            "DELETE FROM comercial";

    // ==============================
    // CRUD BÁSICO
    // ==============================

    public void insert(Comercial c) throws SQLException {
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, c.getId());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getTelefono());
            ps.setString(5, c.getZona());

            ps.executeUpdate();
        }
    }

    public Comercial findById(int id) throws SQLException {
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

    public List<Comercial> findAll() throws SQLException {
        List<Comercial> out = new ArrayList<>();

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

    private Comercial mapRow(ResultSet rs) throws SQLException {
        return new Comercial(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getString("telefono"),
                rs.getString("zona")
        );
    }
}
