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
public class TipoDestino {
      private int idDestino;
    private String descripcionDestino;

    public TipoDestino(int idDestino, String descripcionDestino) {
        this.idDestino = idDestino;
        this.descripcionDestino = descripcionDestino;
    }

    public TipoDestino() {
    }

    public int getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(int idDestino) {
        this.idDestino = idDestino;
    }

    public String getDescripcionDestino() {
        return descripcionDestino;
    }

    public void setDescripcionDestino(String descripcionDestino) {
        this.descripcionDestino = descripcionDestino;
    }
     public static List<TipoDestino> getAll(Connection conn) throws SQLException {
        String sql = "SELECT Id_destino, Descripcion_destino FROM Tipo_destino";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<TipoDestino> l = new ArrayList<>();
            while (rs.next()) {
                l.add(new TipoDestino(
                    rs.getInt(1), rs.getString(2)
                ));
            }
            return l;
        }
    }

    public static TipoDestino getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Descripcion_destino FROM Tipo_destino WHERE Id_destino=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new TipoDestino(id, rs.getString(1));
                return null;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Tipo_destino(Descripcion_destino) VALUES(?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, descripcionDestino);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idDestino = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Tipo_destino SET Descripcion_destino=? WHERE Id_destino=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, descripcionDestino);
            ps.setInt(2, idDestino);
            ps.executeUpdate();
        }
    }

    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Tipo_destino WHERE Id_destino=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDestino);
            ps.executeUpdate();
        }
    }
    @Override
    public String toString() {
        return this.descripcionDestino;
    }
}
