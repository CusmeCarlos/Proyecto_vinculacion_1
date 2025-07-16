/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.gluonhq.charm.glisten.mvc.View;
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
public class EntradaController implements Initializable {

    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private ComboBox<?> cbox_filtrar_por;
    @FXML
    private ComboBox<?> cbox_estado;
    @FXML
    private TableView<?> table_ListaEntradas;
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
    private ComboBox<?> cbox_proveedor;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private TextField txt_precio;
    @FXML
    private Button btn_AgregarEntrada;
    @FXML
    private ComboBox<?> cbox_producto;
    @FXML
    private TextField txt_iva;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    


    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_filtrar_por(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estado(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_proveedor(ActionEvent event) {
    }

    @FXML
    private void acc_btn_AgregarEntrada(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_producto(ActionEvent event) {
    }
    
}