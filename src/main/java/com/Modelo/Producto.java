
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
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author e_d_d
 */
public class Producto {

    private int idProducto, stock, estado;
    private String nombreProducto;
    private double precioUnitario, precio, iva, precioInicial;
    private int idTM;

    public Producto(int idProducto, int stock, int estado, String nombreProducto, double precioUnitario, double precio, double iva, double precioInicial, int idTM) {
        this.idProducto = idProducto;
        this.stock = stock;
        this.estado = estado;
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.precio = precio;
        this.iva = iva;
        this.precioInicial = precioInicial;
        this.idTM = idTM;
    }

    public Producto() {
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public double getPrecioInicial() {
        return precioInicial;
    }

    public void setPrecioInicial(double precioInicial) {
        this.precioInicial = precioInicial;
    }

    public int getIdTM() {
        return idTM;
    }

    public void setIdTM(int idTM) {
        this.idTM = idTM;
    }

    public static List<Producto> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Productos";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            List<Producto> l = new ArrayList<>();
            while (rs.next()) {
                Producto p = new Producto();
                p.idProducto = rs.getInt("Id_producto");
                p.nombreProducto = rs.getString("Nombre_producto");
                p.precioUnitario = rs.getDouble("Precio_unitario");
                p.precio = rs.getDouble("Precio");
                p.stock = rs.getInt("Stock");
                p.idTM = rs.getInt("Id_TM");
                p.iva = rs.getDouble("Iva");
                p.precioInicial = rs.getDouble("Precio_inicial");
                p.estado = rs.getInt("Estado");
                l.add(p);
            }
            return l;
        }
    }

    public static Producto getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT * FROM Productos WHERE Id_producto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Producto p = new Producto();
                p.idProducto = id;
                p.nombreProducto = rs.getString("Nombre_producto");
                p.precioUnitario = rs.getDouble("Precio_unitario");
                p.precio = rs.getDouble("Precio");
                p.stock = rs.getInt("Stock");
                p.idTM = rs.getInt("Id_TM");
                p.iva = rs.getDouble("Iva");
                p.precioInicial = rs.getDouble("Precio_inicial");
                p.estado = rs.getInt("Estado");
                return p;
            }
        }
    }

    public void save(Connection conn) throws SQLException {
        String sql = "INSERT INTO Productos(Nombre_producto,Precio_unitario,Precio,Stock,Id_TM,Iva,Precio_inicial,Estado) VALUES(?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombreProducto);
            ps.setDouble(2, precioUnitario);
            ps.setDouble(3, precio);
            ps.setInt(4, stock);
            ps.setInt(5, idTM);
            ps.setDouble(6, iva);
            ps.setDouble(7, precioInicial);
            ps.setInt(8, estado);
            ps.executeUpdate();
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) {
                    this.idProducto = k.getInt(1);
                }
            }
        }
    }

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Productos SET Nombre_producto=?,Precio_unitario=?,Precio=?,Stock=?,Id_TM=?,Iva=?,Precio_inicial=?,Estado=? WHERE Id_producto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreProducto);
            ps.setDouble(2, precioUnitario);
            ps.setDouble(3, precio);
            ps.setInt(4, stock);
            ps.setInt(5, idTM);
            ps.setDouble(6, iva);
            ps.setDouble(7, precioInicial);
            ps.setInt(8, estado);
            ps.setInt(9, idProducto);
            ps.executeUpdate();
        }
    }

    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Productos SET Estado=0 WHERE Id_producto=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        }
    }
    
    public static List<Producto> getProductosPorEstado(Connection conn, int estado) throws SQLException {
    String sql = "SELECT * FROM Productos WHERE Estado = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, estado);
        ResultSet rs = ps.executeQuery();
        List<Producto> productos = new ArrayList<>();
        
        while (rs.next()) {
            Producto producto = new Producto(
                rs.getInt("Id_producto"),
                rs.getInt("Stock"),
                rs.getInt("Estado"),
                rs.getString("Nombre_producto"),
                rs.getDouble("Precio_unitario"),
                rs.getDouble("Precio"),
                rs.getDouble("Iva"),
                rs.getDouble("Precio_inicial"),
                rs.getInt("Id_TM")
            );
            productos.add(producto);
        }
        return productos;
    }
}


    @Override
    public String toString() {
        return this.nombreProducto;
    }
    
} //fin de la clase










