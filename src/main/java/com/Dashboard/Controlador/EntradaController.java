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

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class EntradaController implements Initializable {

    @FXML
    private View primary;
    @FXML
    private Button btn_listaProvedores;
    @FXML
    private Button btn_Agregarprovedor;
    @FXML
    private ComboBox<?> cbo_filtrarpor;
    @FXML
    private TableView<?> id_tableview;
    @FXML
    private TableColumn<?, ?> columna_nombre;
    @FXML
    private TableColumn<?, ?> columna_correo;
    @FXML
    private TableColumn<?, ?> columna_telefono;
    @FXML
    private TableColumn<?, ?> columna_ubicacion;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void acc_btn_listaProvedores(ActionEvent event) {
    }

    @FXML
    private void acc_Agregarprovedor(ActionEvent event) {
    }

    @FXML
    private void acc_cbo_filtrarpor(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
    }
    
}
