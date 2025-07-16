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
public class DetalleSalida {
        private int idDetalle, idSalida, idProd, cant, estado;
    private double precio;

    public DetalleSalida() {
    }

    public DetalleSalida(int idDetalle, int idSalida, int idProd, int cant, int estado, double precio) {
        this.idDetalle = idDetalle;
        this.idSalida = idSalida;
        this.idProd = idProd;
        this.cant = cant;
        this.estado = estado;
        this.precio = precio;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdSalida() {
        return idSalida;
    }

    public void setIdSalida(int idSalida) {
        this.idSalida = idSalida;
    }

    public int getIdProd() {
        return idProd;
    }

    public void setIdProd(int idProd) {
        this.idProd = idProd;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public static List<DetalleSalida> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Detalle_salida";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<DetalleSalida> l = new ArrayList<>();
            while (rs.next()) {
                DetalleSalida d = new DetalleSalida();
                d.idDetalle = rs.getInt("Id_detalle");
                d.idSalida  = rs.getInt("Id_salida");
                d.idProd    = rs.getInt("Id_prod");
                d.cant      = rs.getInt("Cant");
                d.precio    = rs.getDouble("Precio");
                d.estado    = rs.getInt("Estado");
                l.add(d);
            }
            return l;
        }
    }

    public static DetalleSalida getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_salida,Id_prod,Cant,Precio,Estado FROM Detalle_salida WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                DetalleSalida d = new DetalleSalida();
                d.idDetalle = id;
                d.idSalida  = rs.getInt(1);
                d.idProd    = rs.getInt(2);
                d.cant      = rs.getInt(3);
                d.precio    = rs.getDouble(4);
                d.estado    = rs.getInt(5);
                return d;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Detalle_salida(Id_salida,Id_prod,Cant,Precio,Estado) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idSalida);
            ps.setInt(2, idProd);
            ps.setInt(3, cant);
            ps.setDouble(4, precio);
            ps.setInt(5, estado);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) this.idDetalle = k.getInt(1);
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Detalle_salida SET Id_salida=?,Id_prod=?,Cant=?,Precio=?,Estado=? WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSalida);
            ps.setInt(2, idProd);
            ps.setInt(3, cant);
            ps.setDouble(4, precio);
            ps.setInt(5, estado);
            ps.setInt(6, idDetalle);
            ps.executeUpdate();
        }
    }

    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Detalle_salida SET Estado=0 WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ps.executeUpdate();
        }
    }
}
