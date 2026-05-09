package com.veterinaria.app.dao;

import com.veterinaria.app.model.Dueno;
import com.veterinaria.app.util.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DuenoDao {

    public Dueno buscarPorId(Long id) {

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT id, nombre, telefono, email " +
                     "FROM duenos " +
                     "WHERE id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Dueno d = new Dueno();
                d.setId(rs.getLong("id"));
                d.setNombre(rs.getString("nombre"));
                d.setTelefono(rs.getString("telefono"));
                d.setEmail(rs.getString("email"));
                return d;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, rs);
        }

        return null;
    }

    public List<Dueno> buscarTodos() {

        List<Dueno> lista = new ArrayList<>();
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        String sql = "SELECT id, nombre, telefono, email " +
                     "FROM duenos";

        try {
            conn = DatabaseConnection.getConnection();
            st = conn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Dueno d = new Dueno();
                d.setId(rs.getLong("id"));
                d.setNombre(rs.getString("nombre"));
                d.setTelefono(rs.getString("telefono"));
                d.setEmail(rs.getString("email"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, st, rs);
        }

        return lista;
    }

    public boolean guardar(Dueno dueno) {
        Connection conn = null;
        PreparedStatement ps = null;

        String sql = "INSERT INTO duenos (nombre, documento_identidad, telefono, email, direccion, fecha_registro) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, dueno.getNombre());
            ps.setString(2, dueno.getDocumentoIdentidad());
            ps.setString(3, dueno.getTelefono());
            ps.setString(4, dueno.getEmail());
            ps.setString(5, dueno.getDireccion());
            ps.setTimestamp(6, Timestamp.valueOf(dueno.getFechaRegistro()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, null);
        }

        return false;
    }

    public boolean actualizar(Dueno dueno) {
        Connection conn = null;
        PreparedStatement ps = null;

        String sql = "UPDATE duenos SET nombre = ?, documento_identidad = ?, telefono = ?, email = ?, direccion = ? " +
                     "WHERE id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, dueno.getNombre());
            ps.setString(2, dueno.getDocumentoIdentidad());
            ps.setString(3, dueno.getTelefono());
            ps.setString(4, dueno.getEmail());
            ps.setString(5, dueno.getDireccion());
            ps.setLong(6, dueno.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, null);
        }

        return false;
    }

    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;

        String sql = "DELETE FROM duenos WHERE id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, null);
        }

        return false;
    }

    private void cerrar(Connection c, Statement s, ResultSet r) {
        try {
            if (r != null) r.close();
            if (s != null) s.close();
            if (c != null) c.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}