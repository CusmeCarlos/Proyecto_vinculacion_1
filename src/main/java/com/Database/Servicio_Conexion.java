/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Database;

import com.Modelo.Categoria;
import com.Modelo.ProductoAnadido;
import com.Modelo.ProductoBajoStock;
import com.Modelo.ProductoVendido;
import com.Modelo.Proveedor_frecuente;
import com.Modelo.TipoDeMaterial;
import com.Modelo.Venta;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import com.gluonhq.charm.down.Services;
import com.gluonhq.charm.down.plugins.StorageService;
import java.nio.file.Path;
import java.io.File;
import java.util.Optional;
import com.gluonhq.charm.down.Services;
import com.gluonhq.charm.down.plugins.StorageService;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
/**
 *
 * @author e_d_d
 */
public class Servicio_Conexion {
    

    private static final String DB_NAME = "mindala.db";

    public static Connection conectar() {
        try {
            // Copiar base si no existe
            copyDatabaseIfNeeded();

            // Obtener path a DB
            String dbPath = getDatabasePath();

            // Conectar SQLite
            String url = "jdbc:sqlite:" + dbPath;
            return DriverManager.getConnection(url);

        } catch (Exception e) {
            System.err.println("❌ Error conectando SQLite: " + e.getMessage());
            return null;
        }
    }

    private static void copyDatabaseIfNeeded() throws IOException {
        File dbFile = new File(getDatabasePath());
        if (!dbFile.exists()) {
            // Crear directorios padre si no existen
            dbFile.getParentFile().mkdirs();

            // Abrir recurso empaquetado
            try (InputStream is = Servicio_Conexion.class.getResourceAsStream("/db/" + DB_NAME)) {
                if (is == null) {
                    throw new FileNotFoundException("No se encontró la base en recursos /db/" + DB_NAME);
                }
                Files.copy(is, dbFile.toPath());
                System.out.println("📁 Base copiada a: " + dbFile.getAbsolutePath());
            }
        }
    }

    private static String getDatabasePath() {
      Optional<StorageService> storage = Services.get(StorageService.class);
    if (storage.isPresent()) {
        Optional<File> privateStorageOpt = storage.get().getPrivateStorage();
        if (privateStorageOpt.isPresent()) {
            File privateStorage = privateStorageOpt.get();
            File dbFile = new File(privateStorage, DB_NAME);
            return dbFile.getAbsolutePath();
        } else {
            throw new RuntimeException("No se pudo obtener el path privado del almacenamiento");
        }
    } else {
        // fallback desktop
        String userDir = System.getProperty("user.dir");
        return userDir + File.separator + "db" + File.separator + DB_NAME;
    }
    }
    
    // Método para cargar productos vendidos
    public static ObservableList<ProductoVendido> loadProductosVendidos() {
        ObservableList<ProductoVendido> productosVendidos = FXCollections.observableArrayList();

        String query = "SELECT Nombre_producto, SUM(de.Cant) AS cantidad_vendida, SUM(de.Cant * de.Precio) AS total_vendido " +
                       "FROM Detalle_salida de " +
                       "JOIN Productos p ON de.Id_prod = p.Id_producto " +
                       "GROUP BY p.Id_producto";

        try (Connection conn = Servicio_Conexion.conectar(); // Usamos Servicio_Conexion para obtener la conexión
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nombreProducto = rs.getString("Nombre_producto");
                int cantidadVendida = rs.getInt("cantidad_vendida");
                double totalVendido = rs.getDouble("total_vendido");

                productosVendidos.add(new ProductoVendido(nombreProducto, cantidadVendida, totalVendido));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productosVendidos;
    }

    // Método para cargar últimas ventas
    public static ObservableList<Venta> loadUltimasVentas() {
        ObservableList<Venta> ventas = FXCollections.observableArrayList();

        String query = "SELECT p.Nombre_producto, e.Fecha, de.Cant * de.Precio AS total_venta " +
                       "FROM Detalle_Entrada de " +
                       "JOIN Entrada e ON de.Id_entrada = e.Id_entrada " +
                       "JOIN Productos p ON de.Id_prod = p.Id_producto " +
                       "ORDER BY e.Fecha DESC LIMIT 10";

        try (Connection conn = Servicio_Conexion.conectar(); // Usamos Servicio_Conexion para obtener la conexión
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nombreProducto = rs.getString("Nombre_producto");
                String fecha = rs.getString("Fecha");
                double totalVenta = rs.getDouble("total_venta");

                ventas.add(new Venta(nombreProducto, fecha, totalVenta));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ventas;
    }

    // Método para cargar proveedores frecuentes
    public static ObservableList<Proveedor_frecuente> loadProveedoresFrecuentes() {
        ObservableList<Proveedor_frecuente> proveedores = FXCollections.observableArrayList();

        String query = "SELECT Nombre_proveedor, Telefono_proveedor, Correo_proveedor FROM Proveedor ORDER BY Nombre_proveedor";

        try (Connection conn = Servicio_Conexion.conectar(); // Usamos Servicio_Conexion para obtener la conexión
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("Nombre_proveedor");
                String telefono = rs.getString("Telefono_proveedor");
                String correo = rs.getString("Correo_proveedor");

                proveedores.add(new Proveedor_frecuente(nombre, telefono, correo));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return proveedores;
    }
    
    public static ObservableList<ProductoAnadido> loadProductosAnadidos() {
    ObservableList<ProductoAnadido> productosAnadidos = FXCollections.observableArrayList();

    String query = "SELECT p.Nombre_producto, c.Descripcion AS categoria, p.Fecha_added, p.Precio " +
                   "FROM Productos p " +
                   "JOIN Categoria c ON p.Id_TM = c.Id_categoria " +
                   "ORDER BY p.Fecha_added DESC";

    try (Connection conn = Servicio_Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String nombre = rs.getString("Nombre_producto");
            String categoria = rs.getString("categoria");
            String fechaAnadido = rs.getString("Fecha_added");
            double precio = rs.getDouble("Precio");

            productosAnadidos.add(new ProductoAnadido(nombre, categoria, fechaAnadido, precio));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return productosAnadidos;
}
    
    public static ObservableList<ProductoVendido> loadProductosMenosVendidos() {
    ObservableList<ProductoVendido> productosMenosVendidos = FXCollections.observableArrayList();

    String query = "SELECT p.Nombre_producto, SUM(de.Cant) AS cantidad_vendida, SUM(de.Cant * de.Precio) AS total_vendido " +
                   "FROM Detalle_salida de " +
                   "JOIN Productos p ON de.Id_prod = p.Id_producto " +
                   "GROUP BY p.Id_producto " +
                   "ORDER BY cantidad_vendida ASC";

    try (Connection conn = Servicio_Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String nombre = rs.getString("Nombre_producto");
            int cantidadVendida = rs.getInt("cantidad_vendida");
            double totalVendido = rs.getDouble("total_vendido");

            productosMenosVendidos.add(new ProductoVendido(nombre, cantidadVendida, totalVendido));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return productosMenosVendidos;
}
    
    public static ObservableList<ProductoBajoStock> loadProductosBajosStock() {
    ObservableList<ProductoBajoStock> productosBajosStock = FXCollections.observableArrayList();

    String query = "SELECT Nombre_producto, Stock FROM Productos WHERE Stock < 10"; // Cambiar el valor según lo que definas como bajo stock

    try (Connection conn = Servicio_Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String nombreProducto = rs.getString("Nombre_producto");
            int stock = rs.getInt("Stock");

            productosBajosStock.add(new ProductoBajoStock(nombreProducto, stock));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return productosBajosStock;
    }
    
    
public static ObservableList<Categoria> loadCategorias(int estado) {
    ObservableList<Categoria> categorias = FXCollections.observableArrayList();
    String query = "SELECT Id_categoria, Descripcion, Estado FROM Categoria WHERE Estado = ?";

    try (Connection conn = conectar();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setInt(1, estado);  // Filtro por estado (1 = activos, 0 = inactivos)

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("Id_categoria");
                String descripcion = rs.getString("Descripcion");
                int estadoCategoria = rs.getInt("Estado");
                categorias.add(new Categoria(id, descripcion, estadoCategoria));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return categorias;
}

public static ObservableList<TipoDeMaterial> loadTipoMaterial(int estado) {
    ObservableList<TipoDeMaterial> materiales = FXCollections.observableArrayList();
    String query = "SELECT Id_TM, Id_categoria, Descripcion_Tp, Estado FROM Tipo_de_Material WHERE Estado = ?";

    try (Connection conn = conectar();
         PreparedStatement stmt = conn.prepareStatement(query)) {
        stmt.setInt(1, estado);  // Filtro por estado (1 = activos, 0 = inactivos)

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int idMaterial = rs.getInt("Id_TM");
                int idCategoria = rs.getInt("Id_categoria");
                String descripcionMaterial = rs.getString("Descripcion_Tp");
                int estadoMaterial = rs.getInt("Estado");
                materiales.add(new TipoDeMaterial(idMaterial, idCategoria, descripcionMaterial, estadoMaterial));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return materiales;
}




    
    
    
    
    
    
    
} //fin del codigo 
