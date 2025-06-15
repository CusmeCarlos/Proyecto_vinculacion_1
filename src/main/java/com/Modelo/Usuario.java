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
public class Usuario {
        private int idUsuario;
    private String usuario, clave, nombres, apellido, correo, telefono;
    private int estado;

    public Usuario(int idUsuario, String usuario, String clave, String nombres, String apellido, String correo, String telefono, int estado) {
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.clave = clave;
        this.nombres = nombres;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.estado = estado;
    }

    public Usuario() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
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

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
     public static List<Usuario> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Usuarios";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<Usuario> l = new ArrayList<>();
            while (rs.next()) {
                Usuario u = new Usuario();
                u.idUsuario = rs.getInt("Id_Usuario");
                u.usuario   = rs.getString("Usr_usuario");
                u.clave     = rs.getString("Usr_clave");
                u.nombres   = rs.getString("Usr_nombres");
                u.apellido  = rs.getString("Usr_apellido");
                u.correo    = rs.getString("Usr_correo");
                u.telefono  = rs.getString("Usr_telefono");
                u.estado    = rs.getInt("Usr_estado");
                l.add(u);
            }
            return l;
        }
    }

    public static Usuario getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT * FROM Usuarios WHERE Id_Usuario=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Usuario u = new Usuario();
                u.idUsuario = id;
                u.usuario   = rs.getString("Usr_usuario");
                u.clave     = rs.getString("Usr_clave");
                u.nombres   = rs.getString("Usr_nombres");
                u.apellido  = rs.getString("Usr_apellido");
                u.correo    = rs.getString("Usr_correo");
                u.telefono  = rs.getString("Usr_telefono");
                u.estado    = rs.getInt("Usr_estado");
                return u;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Usuarios(Usr_usuario,Usr_clave,Usr_nombres,Usr_apellido,Usr_correo,Usr_telefono,Usr_estado) VALUES(?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ps.setString(3, nombres);
            ps.setString(4, apellido);
            ps.setString(5, correo);
            ps.setString(6, telefono);
            ps.setInt(7, estado);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idUsuario = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Usuarios SET Usr_usuario=?,Usr_clave=?,Usr_nombres=?,Usr_apellido=?,Usr_correo=?,Usr_telefono=?,Usr_estado=? WHERE Id_Usuario=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            ps.setString(3, nombres);
            ps.setString(4, apellido);
            ps.setString(5, correo);
            ps.setString(6, telefono);
            ps.setInt(7, estado);
            ps.setInt(8, idUsuario);
            ps.executeUpdate();
        }
    }

    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Usuarios SET Usr_estado=0 WHERE Id_Usuario=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
        }
    }
}
