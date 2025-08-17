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
public class DetalleEntrada {
        private int idDetalle, idEntrada, idProd, cant, estado;
    private double precio, iva;

    public DetalleEntrada(int idDetalle, int idEntrada, int idProd, int cant, int estado, double precio, double iva) {
        this.idDetalle = idDetalle;
        this.idEntrada = idEntrada;
        this.idProd = idProd;
        this.cant = cant;
        this.estado = estado;
        this.precio = precio;
        this.iva = iva;
    }

    public DetalleEntrada() {
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(int idEntrada) {
        this.idEntrada = idEntrada;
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

    public double getIva() {
        return iva;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }
    public static List<DetalleEntrada> getAll(Connection conn) throws SQLException {
        String sql = "SELECT * FROM Detalle_Entrada";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            List<DetalleEntrada> l = new ArrayList<>();
            while (rs.next()) {
                DetalleEntrada d = new DetalleEntrada();
                d.idDetalle = rs.getInt("Id_detalle");
                d.idEntrada = rs.getInt("Id_entrada");
                d.idProd    = rs.getInt("Id_prod");
                d.cant      = rs.getInt("Cant");
                d.precio    = rs.getDouble("Precio");
                d.iva       = rs.getDouble("Iva");
                d.estado    = rs.getInt("Estado");
                l.add(d);
            }
            return l;
        }
    }

    public static DetalleEntrada getById(Connection conn, int id) throws SQLException {
        String sql = "SELECT Id_entrada,Id_prod,Cant,Precio,Iva,Estado FROM Detalle_Entrada WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                DetalleEntrada d = new DetalleEntrada();
                d.idDetalle = id;
                d.idEntrada = rs.getInt(1);
                d.idProd    = rs.getInt(2);
                d.cant      = rs.getInt(3);
                d.precio    = rs.getDouble(4);
                d.iva       = rs.getDouble(5);
                d.estado    = rs.getInt(6);
                return d;
            }
        }
    }

public void save(Connection conn) throws SQLException {
    // Validar que el producto existe antes de continuar
    if (Producto.getById(conn, idProd) == null) {
        throw new SQLException("El producto con ID " + idProd + " no existe");
    }
    
    // Iniciar transacción
    conn.setAutoCommit(false);
    
    try {
        // 1. Insertar el detalle de entrada
        String sql = "INSERT INTO Detalle_Entrada(Id_entrada,Id_prod,Cant,Precio,Iva,Estado) VALUES(?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, idEntrada);
            ps.setInt(2, idProd);
            ps.setInt(3, cant);
            ps.setDouble(4, precio);
            ps.setDouble(5, iva);
            ps.setInt(6, estado);
            ps.executeUpdate();
            
            try (ResultSet k = ps.getGeneratedKeys()) {
                if (k.next()) {
                    this.idDetalle = k.getInt(1);
                }
            }
        }
        
        // 2. Solo actualizar si el estado es activo (1)
        if (estado == 1) {
            // Actualizar el stock del producto
            String updateStockSql = "UPDATE Productos SET Stock = Stock + ? WHERE Id_producto = ?";
            try (PreparedStatement psStock = conn.prepareStatement(updateStockSql)) {
                psStock.setInt(1, cant);
                psStock.setInt(2, idProd);
                int rowsAffected = psStock.executeUpdate();
                
                if (rowsAffected == 0) {
                    throw new SQLException("No se pudo actualizar el stock del producto");
                }
            }
            
            // 3. Actualizar precios del producto (opcional)
            String updatePrecioSql = "UPDATE Productos SET Precio_unitario = ?, Precio = ? WHERE Id_producto = ?";
            try (PreparedStatement psPrecio = conn.prepareStatement(updatePrecioSql)) {
                psPrecio.setDouble(1, precio);
                psPrecio.setDouble(2, precio * (1 + iva)); // Precio con IVA incluido
                psPrecio.setInt(3, idProd);
                psPrecio.executeUpdate();
            }
        }
        
        // Confirmar la transacción
        conn.commit();
        
    } catch (SQLException e) {
        // Deshacer la transacción en caso de error
        conn.rollback();
        throw e;
    } finally {
        // Restaurar el auto-commit
        conn.setAutoCommit(true);
    }
}

    public void update(Connection conn) throws SQLException {
        String sql = "UPDATE Detalle_Entrada SET Id_entrada=?,Id_prod=?,Cant=?,Precio=?,Iva=?,Estado=? WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEntrada);
            ps.setInt(2, idProd);
            ps.setInt(3, cant);
            ps.setDouble(4, precio);
            ps.setDouble(5, iva);
            ps.setInt(6, estado);
            ps.setInt(7, idDetalle);
            ps.executeUpdate();
        }
    }

    public void deactivate(Connection conn) throws SQLException {
        String sql = "UPDATE Detalle_Entrada SET Estado=0 WHERE Id_detalle=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ps.executeUpdate();
        }
    }
}
