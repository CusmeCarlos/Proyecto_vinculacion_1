/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * FXML Controller class
 *
 * @author DarkosLaptop
 */
public class Reportes2Controller implements Initializable {

    @FXML
    private Button btn_recientes;
    @FXML
    private Button btn_pendientes;
    @FXML
    private TableView<?> table_productos_menos_vendidos;
    @FXML
    private TableColumn<?, ?> colum_titulo_vendidos;
    @FXML
    private TableColumn<?, ?> colum_total_vendido_menos;
    @FXML
    private TableColumn<?, ?> colum_cantidad_total_productos;
    @FXML
    private TableView<?> table_productos_bajos_stock;
    @FXML
    private TableColumn<?, ?> colum_titulo_bajos;
    @FXML
    private TableColumn<?, ?> colum_stock_bajos;
    @FXML
    private TableView<?> table_proveedores_frecuentes;
    @FXML
    private TableColumn<?, ?> colum_nombre_proveedores;
    @FXML
    private TableColumn<?, ?> colum_telefono_proveedores;
    @FXML
    private TableColumn<?, ?> colum_correo_proveedores;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
