/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author e_d_d
 */
public class Entrada {
        private int idEntrada, idProv, idUsuario;
    private String fecha;

    public Entrada(int idEntrada, int idProv, int idUsuario, String fecha) {
        this.idEntrada = idEntrada;
        this.idProv = idProv;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
    }

    public Entrada() {
    }

    public int getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(int idEntrada) {
        this.idEntrada = idEntrada;
    }

    public int getIdProv() {
        return idProv;
    }

    public void setIdProv(int idProv) {
        this.idProv = idProv;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public static List<Entrada> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Entrada";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Entrada> l = new ArrayList<>();
            while (rs.next()) {
                Entrada e = new Entrada();
                e.idEntrada = rs.getInt("Id_entrada");
                e.idProv    = rs.getInt("Id_prov");
                e.idUsuario = rs.getInt("Id_usuario");
                e.fecha     = rs.getString("Fecha");
                l.add(e);
            }
            return l;
        }
    }

    public static Entrada getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_prov,Id_usuario,Fecha FROM Entrada WHERE Id_entrada=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Entrada(id, rs.getInt(1), rs.getInt(2), rs.getString(3));
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Entrada(Id_prov,Id_usuario,Fecha) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idProv);
            ps.setInt(2, idUsuario);
            ps.setString(3, fecha);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idEntrada = k.getInt(1);
            }
        }
    }
public int saveconID(Connection conn) throws SQLException {
    String sql = "INSERT INTO Entrada(Id_prov,Id_usuario,Fecha) VALUES(?,?,?)";
    try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        ps.setInt(1, idProv);
        ps.setInt(2, idUsuario);
        ps.setString(3, fecha);
        ps.executeUpdate();
        
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                this.idEntrada = rs.getInt(1);
                return this.idEntrada;
            } else {
                throw new SQLException("No se pudo obtener el ID generado para la entrada");
            }
        }
    }
}
    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Entrada SET Id_prov=?,Id_usuario=?,Fecha=? WHERE Id_entrada=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProv);
            ps.setInt(2, idUsuario);
            ps.setString(3, fecha);
            ps.setInt(4, idEntrada);
            ps.executeUpdate();
        }
    }

    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Entrada WHERE Id_entrada=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEntrada);
            ps.executeUpdate();
        }
    }
}
