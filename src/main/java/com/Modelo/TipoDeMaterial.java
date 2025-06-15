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

    public TipoDeMaterial() {}
    public TipoDeMaterial(int id, int cat, String desc) {
        this.idTM = id;
        this.idCategoria = cat;
        this.descripcionTp = desc;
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
     public static List<TipoDeMaterial> getAll(Connection conn) throws SQLException {
        String sql = "SELECT Id_TM, Id_categoria, Descripcion_Tp FROM Tipo_de_Material";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<TipoDeMaterial> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new TipoDeMaterial(
                    rs.getInt(1), rs.getInt(2), rs.getString(3)
                ));
            }
            return list;
        }
    }

    public static TipoDeMaterial getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_categoria, Descripcion_Tp FROM Tipo_de_Material WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TipoDeMaterial(id, rs.getInt(1), rs.getString(2));
                }
                return null;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Tipo_de_Material(Id_categoria, Descripcion_Tp) VALUES(?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idCategoria);
            ps.setString(2, descripcionTp);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idTM = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Tipo_de_Material SET Id_categoria=?, Descripcion_Tp=? WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.setString(2, descripcionTp);
            ps.setInt(3, idTM);
            ps.executeUpdate();
        }
    }

    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Tipo_de_Material WHERE Id_TM=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idTM);
            ps.executeUpdate();
        }
    }
}
