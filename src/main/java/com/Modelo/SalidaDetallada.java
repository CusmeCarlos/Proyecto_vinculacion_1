package com.Modelo;

/**
 *
 * @author Usuario
 */
public class SalidaDetallada {
    private int numeroVisual; // Nueva propiedad para la numeración
    private int idDetalle;
    private int idSalida;
    private String fecha;
    private int idDestino;
    private String destino;
    private int idProducto;
    private String nombreProducto;
    private int cantidad;
    private double precio;
    private int idUsuario;
    private int estado;    
    
    // Getters y setters existentes
    // Nuevo getter y setter para numeroVisual
    public int getNumeroVisual() {
        return numeroVisual;
    }
    
    public void setNumeroVisual(int numeroVisual) {
        this.numeroVisual = numeroVisual;
    }
    
    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }
    
    public int getIdSalida() { return idSalida; }
    public void setIdSalida(int idSalida) { this.idSalida = idSalida; }
    
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    
    public int getIdDestino() { return idDestino; }
    public void setIdDestino(int idDestino) { this.idDestino = idDestino; }
    
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }
    
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }
    
    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}