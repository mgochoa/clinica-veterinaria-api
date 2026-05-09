package com.veterinaria.app.dao;

import com.veterinaria.app.model.Mascota;
import com.veterinaria.app.util.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MascotaDao {

    public Mascota buscarPorId(Long id) {

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT id, nombre, especie, raza, edad, dueno_id " +
                     "FROM mascotas " +
                     "WHERE id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                Mascota m = new Mascota();
                m.setId(rs.getLong("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getInt("edad"));
                m.setIdDueno(rs.getLong("dueno_id"));
                return m;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, rs);
        }

        return null;
    }

    public List<Mascota> buscarTodos() {

        List<Mascota> lista = new ArrayList<>();
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        String sql = "SELECT id, nombre, especie, raza, edad, dueno_id " +
                     "FROM mascotas";

        try {
            conn = DatabaseConnection.getConnection();
            st = conn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Mascota m = new Mascota();
                m.setId(rs.getLong("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getInt("edad"));
                m.setIdDueno(rs.getLong("dueno_id"));
                lista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, st, rs);
        }

        return lista;
    }

    public boolean guardar(Mascota mascota) {
        Connection conn = null;
        PreparedStatement ps = null;

        String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, fecha_nacimiento, sexo, color, peso, dueno_id, fecha_registro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdad());
            ps.setDate(5, Date.valueOf(mascota.getFechaNacimiento()));
            ps.setString(6, mascota.getSexo().name());
            ps.setString(7, mascota.getColor());
            ps.setDouble(8, mascota.getPeso());
            ps.setLong(9, mascota.getIdDueno());
            ps.setDate(10, Date.valueOf(mascota.getFechaRegistro()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, null);
        }

        return false;
    }

    public boolean actualizar(Mascota mascota) {
        Connection conn = null;
        PreparedStatement ps = null;

        String sql = "UPDATE mascotas SET nombre = ?, especie = ?, raza = ?, edad = ?, fecha_nacimiento = ?, sexo = ?, color = ?, peso = ?, dueno_id = ? " +
                     "WHERE id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdad());
            ps.setDate(5, Date.valueOf(mascota.getFechaNacimiento()));
            ps.setString(6, mascota.getSexo().name());
            ps.setString(7, mascota.getColor());
            ps.setDouble(8, mascota.getPeso());
            ps.setLong(9, mascota.getIdDueno());
            ps.setLong(10, mascota.getId());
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

        String sql = "DELETE FROM mascotas WHERE id = ?";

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

    public List<Mascota> buscarPorDueno(int idDueno) {
        List<Mascota> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String sql = "SELECT id, nombre, especie, raza, edad, dueno_id " +
                     "FROM mascotas WHERE dueno_id = ?";

        try {
            conn = DatabaseConnection.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, idDueno);
            rs = ps.executeQuery();

            while (rs.next()) {
                Mascota m = new Mascota();
                m.setId(rs.getLong("id"));
                m.setNombre(rs.getString("nombre"));
                m.setEspecie(rs.getString("especie"));
                m.setRaza(rs.getString("raza"));
                m.setEdad(rs.getInt("edad"));
                m.setIdDueno(rs.getLong("dueno_id"));
                lista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            cerrar(conn, ps, rs);
        }

        return lista;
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
