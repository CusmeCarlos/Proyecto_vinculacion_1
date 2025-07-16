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
    private Button btn_Agregarprovedor;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private ComboBox<?> cbox_filtrar_por;
    @FXML
    private TableView<?> table_ListaProveedores;
    @FXML
    private TableColumn<?, ?> colum_nombre;
    @FXML
    private TableColumn<?, ?> colum_correo;
    @FXML
    private TableColumn<?, ?> colum_telefono;
    @FXML
    private TableColumn<?, ?> colum_ubicacion;
    @FXML
    private TextField txt_nombre;
    @FXML
    private TextField txt_correo;
    @FXML
    private TextField txt_telefono;
    @FXML
    private TextField txt_ubicacion;
    @FXML
    private ComboBox<?> cbox_estado;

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
    private void acc_btn_Agregarprovedor(ActionEvent event) {
    }
    
}
