/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author DarkosLaptop
 */
public class ProductoVendido {
    private SimpleStringProperty nombreProducto;
    private SimpleIntegerProperty cantidadVendida;
    private SimpleDoubleProperty totalVendido;

    // Constructor
    public ProductoVendido(String nombreProducto, int cantidadVendida, double totalVendido) {
        this.nombreProducto = new SimpleStringProperty(nombreProducto);
        this.cantidadVendida = new SimpleIntegerProperty(cantidadVendida);
        this.totalVendido = new SimpleDoubleProperty(totalVendido);
    }

    // Getters y setters
    public String getNombreProducto() {
        return nombreProducto.get();
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto.set(nombreProducto);
    }

    public SimpleStringProperty getNombreProductoProperty() {
        return nombreProducto;
    }

    public int getCantidadVendida() {
        return cantidadVendida.get();
    }

    public void setCantidadVendida(int cantidadVendida) {
        this.cantidadVendida.set(cantidadVendida);
    }

    public SimpleIntegerProperty getCantidadVendidaProperty() {
        return cantidadVendida;
    }

    public double getTotalVendido() {
        return totalVendido.get();
    }

    public void setTotalVendido(double totalVendido) {
        this.totalVendido.set(totalVendido);
    }

    public SimpleDoubleProperty getTotalVendidoProperty() {
        return totalVendido;
    }
    
}
