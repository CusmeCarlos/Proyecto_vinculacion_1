/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author DarkosLaptop
 */
public class Proveedor_frecuente {
    private SimpleStringProperty nombre;
    private SimpleStringProperty telefono;
    private SimpleStringProperty correo;

    // Constructor
    public Proveedor_frecuente(String nombre, String telefono, String correo) {
        this.nombre = new SimpleStringProperty(nombre);
        this.telefono = new SimpleStringProperty(telefono);
        this.correo = new SimpleStringProperty(correo);
    }

    // Getters y Setters
    public String getNombre() {
        return nombre.get();
    }

    public void setNombre(String nombre) {
        this.nombre.set(nombre);
    }

    public SimpleStringProperty getNombreProperty() {
        return nombre;
    }

    public String getTelefono() {
        return telefono.get();
    }

    public void setTelefono(String telefono) {
        this.telefono.set(telefono);
    }

    public SimpleStringProperty getTelefonoProperty() {
        return telefono;
    }

    public String getCorreo() {
        return correo.get();
    }

    public void setCorreo(String correo) {
        this.correo.set(correo);
    }

    public SimpleStringProperty getCorreoProperty() {
        return correo;
    }
    
}
