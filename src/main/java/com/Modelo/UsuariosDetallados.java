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
public class UsuariosDetallados extends Usuario{
    // Variable estática para mantener la sesión activa del usuario
    private static UsuariosDetallados usuarioSesion;

    public UsuariosDetallados() {
        super(); // Llama al constructor vacío de Usuario
    }

    public UsuariosDetallados(Usuario u) {
        // Copiar atributos del objeto Usuario recibido
        super(u.getIdUsuario(), u.getUsuario(), u.getClave(), u.getNombres(), u.getApellido(), u.getCorreo(), u.getTelefono(), u.getEstado());
    }

    // Obtener el usuario que está en sesión
    public static UsuariosDetallados getUsuarioSesion() {
        return usuarioSesion;
    }

    // Establecer el usuario que está en sesión
    public static void setUsuarioSesion(Usuario usuario) {
        // Se puede crear un objeto extendido usando los datos de un Usuario base
        usuarioSesion = new UsuariosDetallados(usuario);
    }

    // Método opcional para limpiar sesión
    public static void cerrarSesion() {
        usuarioSesion = null;
    }
    
    // Entradas por ID de usuario
    public static List<EntradaDetallada> getEntradasPorUsuario(Connection conn, int idUsuario) throws SQLException {
        String sql =
            "SELECT E.Id_entrada, E.Fecha, P.Id_proveedor, P.Nombre_proveedor, " +
            "D.Id_prod, PR.Nombre_producto, D.Cant, D.Precio, D.Iva, D.Estado, D.Id_detalle " +
            "FROM Entrada E " +
            "JOIN Proveedor P ON E.Id_prov = P.Id_proveedor " +
            "JOIN Detalle_Entrada D ON E.Id_entrada = D.Id_entrada " +
            "JOIN Productos PR ON D.Id_prod = PR.Id_producto " +
            "WHERE E.Id_usuario = ?";

        List<EntradaDetallada> lista = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                EntradaDetallada e = new EntradaDetallada();
                e.setIdEntrada(rs.getInt("Id_entrada"));
                e.setFecha(rs.getString("Fecha"));
                e.setIdProveedor(rs.getInt("Id_proveedor"));
                e.setNombreProveedor(rs.getString("Nombre_proveedor"));
                e.setIdProducto(rs.getInt("Id_prod"));
                e.setNombreProducto(rs.getString("Nombre_producto"));
                e.setCantidad(rs.getInt("Cant"));
                e.setPrecio(rs.getDouble("Precio"));
                e.setIva(rs.getDouble("Iva"));
                e.setEstado(rs.getInt("Estado"));
                e.setIdDetalle(rs.getInt("Id_detalle"));
                lista.add(e);
            }
        }
        return lista;
    }

    // Salidas por ID de usuario
    public static List<SalidaDetallada> getSalidasPorUsuario(Connection conn, int idUsuario) throws SQLException {
    String sql =
        "SELECT D.Id_detalle, S.Id_salida, S.Fecha, S.Id_usuario, TD.Id_destino, TD.Descripcion_destino, " +
        "D.Id_prod, P.Nombre_producto, D.Cant, D.Precio, D.Estado " +
        "FROM Salida S " +
        "JOIN Tipo_destino TD ON S.Id_destino = TD.Id_destino " +
        "JOIN Detalle_salida D ON S.Id_salida = D.Id_salida " +
        "JOIN Productos P ON D.Id_prod = P.Id_producto " +
        "WHERE S.Id_usuario = ? AND D.Estado = 1 " +
        "ORDER BY S.Fecha DESC, S.Id_salida DESC"; // ⭐ CLAVE: Ordenar por fecha y ID descendente

    List<SalidaDetallada> lista = new ArrayList<>();
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            SalidaDetallada s = new SalidaDetallada();
            
            // Campos existentes
            s.setIdSalida(rs.getInt("Id_salida"));
            s.setFecha(rs.getString("Fecha"));
            s.setIdDestino(rs.getInt("Id_destino"));
            s.setDestino(rs.getString("Descripcion_destino"));
            s.setIdProducto(rs.getInt("Id_prod"));
            s.setNombreProducto(rs.getString("Nombre_producto"));
            s.setCantidad(rs.getInt("Cant"));
            s.setPrecio(rs.getDouble("Precio"));
            
            // Campos agregados
            s.setIdDetalle(rs.getInt("Id_detalle"));
            s.setIdUsuario(rs.getInt("Id_usuario"));
            s.setEstado(rs.getInt("Estado"));
            
            lista.add(s);
        }
    }
    return lista;
}
    
    
    // Salidas por ID de usuario - Últimas 20 registros
    public static List<SalidaDetallada> get20SalidasPorUsuario(Connection conn, int idUsuario) throws SQLException {
    String sql =
        "SELECT D.Id_detalle, S.Id_salida, S.Fecha, S.Id_usuario, TD.Id_destino, TD.Descripcion_destino, " +
        "D.Id_prod, P.Nombre_producto, D.Cant, D.Precio, D.Estado " +
        "FROM Salida S " +
        "JOIN Tipo_destino TD ON S.Id_destino = TD.Id_destino " +
        "JOIN Detalle_salida D ON S.Id_salida = D.Id_salida " +
        "JOIN Productos P ON D.Id_prod = P.Id_producto " +
        "WHERE S.Id_usuario = ? AND D.Estado = 1 " +
        "ORDER BY S.Fecha DESC, S.Id_salida DESC " +
        "LIMIT 20";

    List<SalidaDetallada> lista = new ArrayList<>();
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            SalidaDetallada s = new SalidaDetallada();
            
            
            s.setIdSalida(rs.getInt("Id_salida"));
            s.setFecha(rs.getString("Fecha"));
            s.setIdDestino(rs.getInt("Id_destino"));
            s.setDestino(rs.getString("Descripcion_destino"));
            s.setIdProducto(rs.getInt("Id_prod"));
            s.setNombreProducto(rs.getString("Nombre_producto"));
            s.setCantidad(rs.getInt("Cant"));
            s.setPrecio(rs.getDouble("Precio"));
            s.setIdDetalle(rs.getInt("Id_detalle"));  
            s.setIdUsuario(rs.getInt("Id_usuario")); 
            s.setEstado(rs.getInt("Estado"));  
            
            lista.add(s);
        }
    }
    
    return lista;
}
    
    // Salida total, recuento total de registros.
    public static int getTotalSalidasPorUsuario(Connection conn, int idUsuario) throws SQLException {
    String sql = "SELECT COUNT(*) as total FROM Salida S " +
                "JOIN Detalle_salida D ON S.Id_salida = D.Id_salida " +
                "WHERE S.Id_usuario = ? AND D.Estado = 1";
    
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("total");
        }
    }
    return 0;
    }
    
    // TODAS las salidas eliminadas por ID de usuario (sin límite de 20)
    public static List<SalidaDetallada> getSalidasEliminadasPorUsuario(Connection conn, int idUsuario) throws SQLException {
    String sql =
        "SELECT D.Id_detalle, S.Id_salida, S.Fecha, S.Id_usuario, TD.Id_destino, TD.Descripcion_destino, " +
        "D.Id_prod, P.Nombre_producto, D.Cant, D.Precio, D.Estado " +
        "FROM Salida S " +
        "JOIN Tipo_destino TD ON S.Id_destino = TD.Id_destino " +
        "JOIN Detalle_salida D ON S.Id_salida = D.Id_salida " +
        "JOIN Productos P ON D.Id_prod = P.Id_producto " +
        "WHERE S.Id_usuario = ? AND D.Estado = 0 " +  // Estado = 0 para eliminados
        "ORDER BY S.Fecha DESC, S.Id_salida DESC";  

    List<SalidaDetallada> lista = new ArrayList<>();
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            SalidaDetallada s = new SalidaDetallada();
            
            s.setIdSalida(rs.getInt("Id_salida"));
            s.setFecha(rs.getString("Fecha"));
            s.setIdDestino(rs.getInt("Id_destino"));
            s.setDestino(rs.getString("Descripcion_destino"));
            s.setIdProducto(rs.getInt("Id_prod"));
            s.setNombreProducto(rs.getString("Nombre_producto"));
            s.setCantidad(rs.getInt("Cant"));
            s.setPrecio(rs.getDouble("Precio"));
            s.setIdDetalle(rs.getInt("Id_detalle"));  
            s.setIdUsuario(rs.getInt("Id_usuario")); 
            s.setEstado(rs.getInt("Estado"));  
            
            lista.add(s);
        }
    }
    
    return lista;
}

    // Locales por ID de usuario
    public static List<LocalDetallado> getLocalesPorUsuario(Connection conn, int idUsuario) throws SQLException {
    // ✨ CAMBIO: Agregar ORDER BY Id_local DESC para que el más reciente aparezca primero
    String sql =
        "SELECT L.Id_local, L.Descripcion_local, TP.Id_puesto, TP.Descripcion AS Puesto " +
        "FROM Locales L " +
        "JOIN Tipo_de_Puesto TP ON L.Id_puesto = TP.Id_puesto " +
        "WHERE L.Id_usuario = ? " +
        "ORDER BY L.Id_local DESC"; // ✨ NUEVA LÍNEA: Ordenar por ID descendente

    List<LocalDetallado> lista = new ArrayList<>();
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, idUsuario);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            LocalDetallado l = new LocalDetallado();
            l.setIdLocal(rs.getInt("Id_local"));
            l.setDescripcionLocal(rs.getString("Descripcion_local"));
            l.setIdPuesto(rs.getInt("Id_puesto"));
            l.setPuesto(rs.getString("Puesto"));
            lista.add(l);
        }
    }
    return lista;
}
    

    public static int getTotalLocalesPorUsuario(Connection conn, int idUsuario) throws SQLException {
    String sql = "SELECT COUNT(*) FROM Locales WHERE Id_usuario = ?";
    
    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, idUsuario);
        
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
            return 0;
        }
    }
}
}
