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
public class TipoDeMaterial {
    private int idTM;
    private int idCategoria;
    private String descripcionTp;
    private int estado; // Columna adicional para el estado (activo/inactivo)

    public TipoDeMaterial() {}

    public TipoDeMaterial(int idTM, int idCategoria, String descripcionTp, int estado) {
        this.idTM = idTM;
        this.idCategoria = idCategoria;
        this.descripcionTp = descripcionTp;
        this.estado = estado;
    }

    public int getIdTM() {
        return idTM;
    }

    public void setIdTM(int idTM) {
        this.idTM = idTM;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescripcionTp() {
        return descripcionTp;
    }

    public void setDescripcionTp(String descripcionTp) {
        this.descripcionTp = descripcionTp;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    

    // Método para obtener todos los registros de la tabla "Tipo_de_Material"
    public static List<TipoDeMaterial> getAll(Connection conn) throws SQLException {
        String sql = "SELECT Id_TM, Id_categoria, Descripcion_Tp, Estado FROM Tipo_de_Material";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<TipoDeMaterial> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new TipoDeMaterial(
                    rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getInt(4) // Incluyendo el estado
                ));
            }
            return list;
        }
    }

    // Obtener un registro por ID
    public static TipoDeMaterial getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_categoria, Descripcion_Tp, Estado FROM Tipo_de_Material WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TipoDeMaterial(id, rs.getInt(1), rs.getString(2), rs.getInt(3));
                }
                return null;
            }
        }
    }

    // Guardar un nuevo registro en la tabla
    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Tipo_de_Material(Id_categoria, Descripcion_Tp, Estado) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idCategoria);
            ps.setString(2, descripcionTp);
            ps.setInt(3, estado); // Insertando el valor de estado
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idTM = k.getInt(1); // Obtener el ID generado
            }
        }
    }

    // Actualizar un registro existente
    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Tipo_de_Material SET Id_categoria=?, Descripcion_Tp=?, Estado=? WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.setString(2, descripcionTp);
            ps.setInt(3, estado); // Actualizando el estado
            ps.setInt(4, idTM);
            ps.executeUpdate();
        }
    }

    // Eliminar un registro de la tabla
    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Tipo_de_Material WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTM);
            ps.executeUpdate();
        }
    }
    
    public static List<TipoDeMaterial> getAllActivos(Connection conn) throws SQLException {
    List<TipoDeMaterial> tiposDeMaterial = new ArrayList<>();
    String sql = "SELECT * FROM Tipo_de_Material WHERE Estado = 1"; // Filtrar solo los activos

    try (PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            TipoDeMaterial tipoDeMaterial = new TipoDeMaterial();
            tipoDeMaterial.setIdTM(rs.getInt("Id_TM"));
            tipoDeMaterial.setDescripcionTp(rs.getString("Descripcion_Tp"));
            tipoDeMaterial.setEstado(rs.getInt("Estado"));
            // Agregar el objeto a la lista
            tiposDeMaterial.add(tipoDeMaterial);
        }
    }

    return tiposDeMaterial;
}

    @Override
    public String toString() {
        return this.descripcionTp;
    }
    
    
    
} //fin
