/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author DarkosLaptop
 */
public class ProductoAnadido {
    
    private SimpleStringProperty nombre;
    private SimpleStringProperty categoria;
    private SimpleStringProperty fechaAnadido;
    private SimpleDoubleProperty precio;

    // Constructor
    public ProductoAnadido(String nombre, String categoria, String fechaAnadido, double precio) {
        this.nombre = new SimpleStringProperty(nombre);
        this.categoria = new SimpleStringProperty(categoria);
        this.fechaAnadido = new SimpleStringProperty(fechaAnadido);
        this.precio = new SimpleDoubleProperty(precio);
    }

    // Getters y Setters
    public String getNombre() {
        return nombre.get();
    }

    public String getCategoria() {
        return categoria.get();
    }

    public String getFechaAnadido() {
        return fechaAnadido.get();
    }

    public double getPrecio() {
        return precio.get();
    }

    public SimpleStringProperty getNombreProperty() {
        return nombre;
    }

    public SimpleStringProperty getCategoriaProperty() {
        return categoria;
    }

    public SimpleStringProperty getFechaAnadidoProperty() {
        return fechaAnadido;
    }

    public SimpleDoubleProperty getPrecioProperty() {
        return precio;
    }
    
}
