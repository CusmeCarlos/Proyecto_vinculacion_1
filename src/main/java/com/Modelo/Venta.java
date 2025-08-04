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
public class Venta {
    
    private SimpleStringProperty titulo;
    private SimpleStringProperty fecha;
    private SimpleDoubleProperty ventaTotal;

    // Constructor
    public Venta(String titulo, String fecha, double ventaTotal) {
        this.titulo = new SimpleStringProperty(titulo);
        this.fecha = new SimpleStringProperty(fecha);
        this.ventaTotal = new SimpleDoubleProperty(ventaTotal);
    }

    // Getters y setters
    public String getTitulo() {
        return titulo.get();
    }

    public void setTitulo(String titulo) {
        this.titulo.set(titulo);
    }

    public SimpleStringProperty getTituloProperty() {
        return titulo;
    }

    public String getFecha() {
        return fecha.get();
    }

    public void setFecha(String fecha) {
        this.fecha.set(fecha);
    }

    public SimpleStringProperty getFechaProperty() {
        return fecha;
    }

    public double getVentaTotal() {
        return ventaTotal.get();
    }

    public void setVentaTotal(double ventaTotal) {
        this.ventaTotal.set(ventaTotal);
    }

    public SimpleDoubleProperty getVentaTotalProperty() {
        return ventaTotal;
    }
    
}
