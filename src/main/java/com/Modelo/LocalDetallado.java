/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

/**
 *
 * @author Usuario
 */
public class LocalDetallado {
    private int idLocal;
    private String descripcionLocal;
    private int idPuesto;
    private String puesto;
    // NUEVO CAMPO para numeración visual
    private int numeroVisual;

    // Getters y setters
    public int getIdLocal() { return idLocal; }
    public void setIdLocal(int idLocal) { this.idLocal = idLocal; }

    public String getDescripcionLocal() { return descripcionLocal; }
    public void setDescripcionLocal(String descripcionLocal) { this.descripcionLocal = descripcionLocal; }

    public int getIdPuesto() { return idPuesto; }
    public void setIdPuesto(int idPuesto) { this.idPuesto = idPuesto; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    
    // NUEVOS MÉTODOS para numeroVisual
    public int getNumeroVisual() {
        return numeroVisual;
    }
    
    public void setNumeroVisual(int numeroVisual) {
        this.numeroVisual = numeroVisual;
    }
}
