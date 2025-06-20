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
public class Categoria {
      private int idCategoria;
    private String descripcion;

    public Categoria() {}
    public Categoria(int id, String desc) {
        this.idCategoria = id;
        this.descripcion = desc;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
     public static List<Categoria> getAll(Connection conn) throws SQLException {
        String sql = "SELECT Id_categoria, Descripcion FROM Categoria";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Categoria> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new Categoria(rs.getInt(1), rs.getString(2)));
            }
            return list;
        }
    }

    // get by id
    public static Categoria getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Descripcion FROM Categoria WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categoria(id, rs.getString(1));
                }
                return null;
            }
        }
    }

    // insert
    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Categoria(Descripcion) VALUES(?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, descripcion);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) this.idCategoria = keys.getInt(1);
            }
        }
    }

    // update
    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Categoria SET Descripcion=? WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, descripcion);
            ps.setInt(2, idCategoria);
            ps.executeUpdate();
        }
    }

    // delete
    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Categoria WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        }
    }
}
