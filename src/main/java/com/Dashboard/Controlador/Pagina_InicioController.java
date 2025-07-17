/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.gluonhq.charm.glisten.mvc.View;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * FXML Controller class
 *
 * @author DarkosLaptop
 */
public class Pagina_InicioController implements Initializable {

    @FXML
    private Label label_bienvenido;
    @FXML
    private Button btn_usuarios;
    @FXML
    private Button btn_locales;
    @FXML
    private Button btn_entradas;
    @FXML
    private Button btn_salidas;
    @FXML
    private Button btn_proveedores1;
    @FXML
    private Button btn_productos1;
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
    @FXML
    private View Inicio;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
        // TODO
    }    
    
}
