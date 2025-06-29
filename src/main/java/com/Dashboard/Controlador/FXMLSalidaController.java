/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLSalidaController implements Initializable {

    @FXML
    private ComboBox<?> cbox_filtrar_por;
    @FXML
    private TableView<?> table_Lista_de_salidas;
    @FXML
    private TableColumn<?, ?> colum_proveedor;
    @FXML
    private TableColumn<?, ?> colum_producto;
    @FXML
    private TableColumn<?, ?> colum_cantidad;
    @FXML
    private TableColumn<?, ?> colum_precio;
    @FXML
    private TableColumn<?, ?> colum_iva;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private TextField txt_tipo;
    @FXML
    private ComboBox<?> cbox_destino;
    @FXML
    private ComboBox<?> cbox_producto;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private Button btn_agregar_tipo;
    @FXML
    private TextField txt_precio;
    @FXML
    private ComboBox<?> cbox_estado;
    @FXML
    private Button btn_agregar_salida;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void acc_cbox_filtrar_por(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
    }

    @FXML
    private void acc_txt_tipo(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_destino(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_producto(ActionEvent event) {
    }

    @FXML
    private void acc_txt_cantidad(ActionEvent event) {
    }

    @FXML
    private void acc_btn_agregar_tipo(ActionEvent event) {
    }

    @FXML
    private void acc_txt_precio(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estado(ActionEvent event) {
    }

    @FXML
    private void acc_btn_agregar_salida(ActionEvent event) {
    }
    
}
