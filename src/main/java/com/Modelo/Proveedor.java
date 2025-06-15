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
public class Proveedor {
        private int idProveedor;
    private String nombre, correo, telefono, ubicacion;
    private int estado;

    public Proveedor(int idProveedor, String nombre, String correo, String telefono, String ubicacion, int estado) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }

    public Proveedor() {
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    public static List<Proveedor> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Proveedor";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Proveedor> l = new ArrayList<>();
            while (rs.next()) {
                Proveedor p = new Proveedor();
                p.idProveedor = rs.getInt("Id_proveedor");
                p.nombre      = rs.getString("Nombre_proveedor");
                p.correo      = rs.getString("Correo_proveedor");
                p.telefono    = rs.getString("Telefono_proveedor");
                p.ubicacion   = rs.getString("Ubicacion");
                p.estado      = rs.getInt("Estado");
                l.add(p);
            }
            return l;
        }
    }

    public static Proveedor getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT * FROM Proveedor WHERE Id_proveedor=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Proveedor p = new Proveedor();
                p.idProveedor = id;
                p.nombre      = rs.getString("Nombre_proveedor");
                p.correo      = rs.getString("Correo_proveedor");
                p.telefono    = rs.getString("Telefono_proveedor");
                p.ubicacion   = rs.getString("Ubicacion");
                p.estado      = rs.getInt("Estado");
                return p;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Proveedor(Nombre_proveedor,Correo_proveedor,Telefono_proveedor,Ubicacion,Estado) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setString(4, ubicacion);
            ps.setInt(5, estado);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idProveedor = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Proveedor SET Nombre_proveedor=?,Correo_proveedor=?,Telefono_proveedor=?,Ubicacion=?,Estado=? WHERE Id_proveedor=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setString(4, ubicacion);
            ps.setInt(5, estado);
            ps.setInt(6, idProveedor);
            ps.executeUpdate();
        }
    }

    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Proveedor SET Estado=0 WHERE Id_proveedor=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProveedor);
            ps.executeUpdate();
        }
    }
}
