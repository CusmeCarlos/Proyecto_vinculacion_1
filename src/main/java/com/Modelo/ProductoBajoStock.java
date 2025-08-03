/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author DarkosLaptop
 */
public class ProductoBajoStock {
    private SimpleStringProperty nombreProducto;
    private SimpleIntegerProperty stock;

    // Constructor
    public ProductoBajoStock(String nombreProducto, int stock) {
        this.nombreProducto = new SimpleStringProperty(nombreProducto);
        this.stock = new SimpleIntegerProperty(stock);
    }

    // Métodos de acceso para las propiedades
    public String getNombreProducto() {
        return nombreProducto.get();
    }

    public int getStock() {
        return stock.get();
    }

    // Métodos de propiedad
    public SimpleStringProperty getNombreProductoProperty() {
        return nombreProducto;
    }

    public SimpleIntegerProperty getStockProperty() {
        return stock;
    }
}
