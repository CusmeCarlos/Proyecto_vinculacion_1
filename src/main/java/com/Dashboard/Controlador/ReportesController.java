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
public class ReportesController implements Initializable {

    @FXML
    private Button btn_recientes;
    @FXML
    private Button btn_pendientes;
    @FXML
    private TableView<?> table_productos_vendidos;
    @FXML
    private TableColumn<?, ?> colum_titulo;
    @FXML
    private TableColumn<?, ?> colum_total_vendido;
    @FXML
    private TableColumn<?, ?> colum_cantidad_total;
    @FXML
    private TableView<?> table_ultimas_ventas;
    @FXML
    private TableColumn<?, ?> colum_titulo_ventas;
    @FXML
    private TableColumn<?, ?> colum_fecha_ventas;
    @FXML
    private TableColumn<?, ?> colum_venta_total;
    @FXML
    private TableView<?> table_productos_anadidos;
    @FXML
    private TableColumn<?, ?> colum_nombre;
    @FXML
    private TableColumn<?, ?> colum_categoria;
    @FXML
    private TableColumn<?, ?> colum_fecha_anadidos;
    @FXML
    private TableColumn<?, ?> colum_precio_anadidos;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
