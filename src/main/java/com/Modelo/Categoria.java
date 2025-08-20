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
    private int estado;

    public Categoria() {}

    public Categoria(int idCategoria, String descripcion, int estado) {
        this.idCategoria = idCategoria;
        this.descripcion = descripcion;
        this.estado = estado;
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    // Obtener todas las categorías, filtrando por estado si es necesario
    public static List<Categoria> getAll(Connection conn) throws SQLException {
    String sql = "SELECT Id_categoria, Descripcion, Estado FROM Categoria";
    try (PreparedStatement ps = conn.prepareStatement(sql); 
         ResultSet rs = ps.executeQuery()) {
        List<Categoria> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Categoria(rs.getInt("Id_categoria"), rs.getString("Descripcion"), rs.getInt("Estado")));
        }
        return list;
    }
}


    // Obtener una categoría por ID
    public static Categoria getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Descripcion, Estado FROM Categoria WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Categoria(id, rs.getString("Descripcion"), rs.getInt("Estado"));
            }
            return null;
        }
    }

    // Insertar una nueva categoría
    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Categoria(Descripcion, Estado) VALUES(?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, descripcion);
            ps.setInt(2, estado); // Incluir estado
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                this.idCategoria = keys.getInt(1);
            }
        }
    }

    // Actualizar una categoría
    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Categoria SET Descripcion=?, Estado=? WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, descripcion);
            ps.setInt(2, estado); // Incluir estado
            ps.setInt(3, idCategoria);
            ps.executeUpdate();
        }
    }

    // Eliminar una categoría
    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Categoria WHERE Id_categoria=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        }
    }
    
    @Override
    public String toString() {
        return descripcion;  // Muestra la descripción de la categoría en el ComboBox
    }
    
    
    
} //fin de la clase


