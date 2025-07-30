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
public class Salida {
        private int idSalida, idDestino, idUsuario;
    private String fecha;

    public Salida(int idSalida, int idDestino, int idUsuario, String fecha) {
        this.idSalida = idSalida;
        this.idDestino = idDestino;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
    }

    public Salida() {
    }

    public int getIdSalida() {
        return idSalida;
    }

    public void setIdSalida(int idSalida) {
        this.idSalida = idSalida;
    }

    public int getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(int idDestino) {
        this.idDestino = idDestino;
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
     public static List<Salida> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Salida";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Salida> l = new ArrayList<>();
            while (rs.next()) {
                Salida s = new Salida();
                s.idSalida   = rs.getInt("Id_salida");
                s.idDestino  = rs.getInt("Id_destino");
                s.idUsuario  = rs.getInt("Id_usuario");
                s.fecha      = rs.getString("Fecha");
                l.add(s);
            }
            return l;
        }
    }

    public static Salida getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_destino,Id_usuario,Fecha FROM Salida WHERE Id_salida=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Salida(id, rs.getInt(1), rs.getInt(2), rs.getString(3));
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Salida(Id_destino,Id_usuario,Fecha) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idDestino);
            ps.setInt(2, idUsuario);
            ps.setString(3, fecha);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idSalida = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Salida SET Id_destino=?,Id_usuario=?,Fecha=? WHERE Id_salida=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDestino);
            ps.setInt(2, idUsuario);
            ps.setString(3, fecha);
            ps.setInt(4, idSalida);
            ps.executeUpdate();
        }
    }
    
    
/**
    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Salida WHERE Id_salida=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSalida);
            ps.executeUpdate();
        }
    }
    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Detalle_salida SET Estado=0 WHERE Id_salida=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSalida);
            ps.executeUpdate();
        }
    } 
    * */
    public void delete(Connection conn) throws SQLException {
    String sqlUpdateDetalle = "UPDATE Detalle_salida SET Estado=0 WHERE Id_salida=?";
    String sqlDeleteSalida = "DELETE FROM Salida WHERE Id_salida=?";

    try (
        PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateDetalle);
        PreparedStatement psDelete = conn.prepareStatement(sqlDeleteSalida)
    ) {
        // Primero actualizar Detalle_salida
        psUpdate.setInt(1, idSalida);
        psUpdate.executeUpdate();

        // Luego eliminar de Salida
        psDelete.setInt(1, idSalida);
        psDelete.executeUpdate();
    }
}

}