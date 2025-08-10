/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class ProductosDetallados extends Producto {
    private int idProducto;
    private String nombreProducto;
    private double precioUnitario;
    private double precio;
    private int stock;
    private double iva;
    private double precioInicial;
    private int idTM;
    private String tipoMaterial;
    private int idCategoria;
    private String categoria;

    public ProductosDetallados() {
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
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

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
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

    public String getTipoMaterial() {
        return tipoMaterial;
    }

    public void setTipoMaterial(String tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public static ProductosDetallados getProductoDetalladoPorId(Connection conn, int idProducto) throws SQLException {
        String sql =
            "SELECT PR.Id_producto, PR.Nombre_producto, PR.Precio_unitario, PR.Precio, PR.Stock, PR.Iva, PR.Precio_inicial, " +
            "TM.Id_TM, TM.Descripcion_Tp AS Tipo_Material, C.Id_categoria, C.Descripcion AS Categoria " +
            "FROM Productos PR " +
            "JOIN Tipo_de_Material TM ON PR.Id_TM = TM.Id_TM " +
            "JOIN Categoria C ON TM.Id_categoria = C.Id_categoria " +
            "WHERE PR.Id_producto = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ProductosDetallados p = new ProductosDetallados();
                p.setIdProducto(rs.getInt("Id_producto"));
                p.setNombreProducto(rs.getString("Nombre_producto"));
                p.setPrecioUnitario(rs.getDouble("Precio_unitario"));
                p.setPrecio(rs.getDouble("Precio"));
                p.setStock(rs.getInt("Stock"));
                p.setIva(rs.getDouble("Iva"));
                p.setPrecioInicial(rs.getDouble("Precio_inicial"));
                p.setIdTM(rs.getInt("Id_TM"));
                p.setTipoMaterial(rs.getString("Tipo_Material"));
                p.setIdCategoria(rs.getInt("Id_categoria"));
                p.setCategoria(rs.getString("Categoria"));
                return p;
            }
        }
        return null;
    }
    
    public static List<DetalleEntradaDetallado> getDetalleEntradaPorProducto(Connection conn, int idProducto) throws SQLException {
        String sql =
            "SELECT DE.Id_detalle, DE.Id_entrada, E.Fecha, DE.Id_prod, P.Nombre_producto, DE.Cant, DE.Precio, DE.Iva " +
            "FROM Detalle_Entrada DE " +
            "JOIN Entrada E ON DE.Id_entrada = E.Id_entrada " +
            "JOIN Productos P ON DE.Id_prod = P.Id_producto " +
            "WHERE DE.Id_prod = ?";

        List<DetalleEntradaDetallado> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleEntradaDetallado d = new DetalleEntradaDetallado();
                d.setIdDetalle(rs.getInt("Id_detalle"));
                d.setIdEntrada(rs.getInt("Id_entrada"));
                d.setFecha(rs.getString("Fecha"));
                d.setIdProducto(rs.getInt("Id_prod"));
                d.setNombreProducto(rs.getString("Nombre_producto"));
                d.setCantidad(rs.getInt("Cant"));
                d.setPrecio(rs.getDouble("Precio"));
                d.setIva(rs.getDouble("Iva"));
                lista.add(d);
            }
        }
        return lista;
    }
    
    public static List<DetalleSalidaDetallado> getDetalleSalidaPorProducto(Connection conn, int idProducto) throws SQLException {
        String sql =
            "SELECT DS.Id_detalle, DS.Id_salida, S.Fecha, DS.Id_prod, P.Nombre_producto, DS.Cant, DS.Precio " +
            "FROM Detalle_salida DS " +
            "JOIN Salida S ON DS.Id_salida = S.Id_salida " +
            "JOIN Productos P ON DS.Id_prod = P.Id_producto " +
            "WHERE DS.Id_prod = ?";

        List<DetalleSalidaDetallado> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleSalidaDetallado d = new DetalleSalidaDetallado();
                d.setIdDetalle(rs.getInt("Id_detalle"));
                d.setIdSalida(rs.getInt("Id_salida"));
                d.setFecha(rs.getString("Fecha"));
                d.setIdProducto(rs.getInt("Id_prod"));
                d.setNombreProducto(rs.getString("Nombre_producto"));
                d.setCantidad(rs.getInt("Cant"));
                d.setPrecio(rs.getDouble("Precio"));
                lista.add(d);
            }
        }
        return lista;
    }

    @Override
    public String toString() {
        return nombreProducto; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}
