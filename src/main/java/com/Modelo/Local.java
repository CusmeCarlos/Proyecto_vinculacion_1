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
public class Local {
        private int idLocal, idUsuario, idPuesto;
    private String descripcionLocal;

    public Local(int idLocal,  int idUsuario,String descripcionLocal, int idPuesto ) {
        this.idLocal = idLocal;
        this.idUsuario = idUsuario;
        this.idPuesto = idPuesto;
        this.descripcionLocal = descripcionLocal;
    }

    public Local() {
    }

    public int getIdLocal() {
        return idLocal;
    }

    public void setIdLocal(int idLocal) {
        this.idLocal = idLocal;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public String getDescripcionLocal() {
        return descripcionLocal;
    }

    public void setDescripcionLocal(String descripcionLocal) {
        this.descripcionLocal = descripcionLocal;
    }
      public static List<Local> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Locales";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Local> l = new ArrayList<>();
            while (rs.next()) {
                Local loc = new Local();
                loc.idLocal         = rs.getInt("Id_local");
                loc.idUsuario       = rs.getInt("Id_usuario");
                loc.descripcionLocal= rs.getString("Descripcion_local");
                loc.idPuesto        = rs.getInt("Id_puesto");
                l.add(loc);
            }
            return l;
        }
    }

    public static Local getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_usuario,Descripcion_local,Id_puesto FROM Locales WHERE Id_local=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Local(id, rs.getInt(1), rs.getString(2), rs.getInt(3));
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Locales(Id_usuario,Descripcion_local,Id_puesto) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, descripcionLocal);
            ps.setInt(3, idPuesto);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idLocal = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Locales SET Id_usuario=?,Descripcion_local=?,Id_puesto=? WHERE Id_local=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setString(2, descripcionLocal);
            ps.setInt(3, idPuesto);
            ps.setInt(4, idLocal);
            ps.executeUpdate();
        }
    }

    public void delete(Connection conn) throws SQLException {
        String sql = "DELETE FROM Locales WHERE Id_local=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idLocal);
            ps.executeUpdate();
        }
    }
}
