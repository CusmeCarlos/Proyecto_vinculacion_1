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
public class TipoDePuesto{
   private int idPuesto;
    private String descripcion;

    public TipoDePuesto(int idPuesto, String descripcion) {
        this.idPuesto = idPuesto;
        this.descripcion = descripcion;
    }

    public TipoDePuesto() {
    }

    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
    public static List<TipoDePuesto> getAll(Connection conn) throws SQLException {
        String sql = "SELECT Id_puesto, Descripcion FROM Tipo_de_Puesto";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<TipoDePuesto> l = new ArrayList<>();
            while (rs.next()) {
                l.add(new TipoDePuesto(
                    rs.getInt(1), rs.getString(2)
                ));
            }
            return l;
        }
    }

    public static TipoDePuesto getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Descripcion FROM Tipo_de_Puesto WHERE Id_puesto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new TipoDePuesto(id, rs.getString(1));
                return null;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Tipo_de_Puesto(Descripcion) VALUES(?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, descripcion);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idPuesto = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Tipo_de_Puesto SET Descripcion=? WHERE Id_puesto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, descripcion);
            ps.setInt(2, idPuesto);
            ps.executeUpdate();
        }
    }

    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Tipo_de_Puesto WHERE Id_puesto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPuesto);
            ps.executeUpdate();
        }
    }
    
    @Override
    public String toString() {
        return this.descripcion;
    }
}
