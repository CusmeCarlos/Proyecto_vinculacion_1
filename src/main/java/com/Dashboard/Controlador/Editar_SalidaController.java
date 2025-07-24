/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.Producto;
import com.Modelo.TipoDestino;
import java.net.URL;
import java.sql.Connection;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Ariana
 */
public class Editar_SalidaController implements Initializable {

    @FXML
    private ComboBox<TipoDestino> cbox_destino;
       private int id_destino;
    private int idUsuario;
    @FXML
    private ComboBox<Producto> cbox_producto;
    private int id_producto;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private TextField txt_precio;
    @FXML
    private ComboBox<String> cbox_estado;
    private int estado;
    @FXML
    private Button btn_cancelar;
    @FXML
    private Button btn_actualizar;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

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
    private void acc_txt_precio(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estado(ActionEvent event) {
              
    }

    @FXML
    private void acc_btn_cancelar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_actualizar(ActionEvent event) {
    }
    
}
