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
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Ariana
 */
public class LocalesController implements Initializable {

    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
    @FXML
    private ComboBox<?> filtrar_local;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private Tab tab1;
    @FXML
    private TextField tipo_puesto;
    @FXML
    private Button btn_Agg_tipo;
    @FXML
    private ComboBox<?> selec_categoria;
    @FXML
    private TextField descripcion;
    @FXML
    private Button btn_agg_salida;
    @FXML
    private TableView<?> tabla_locales;
    @FXML
    private TableColumn<?, ?> colum_tipo_puesto;
    @FXML
    private TableColumn<?, ?> colum_descripcion_local;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void eliminarcategoria(ActionEvent event) {
    }

    @FXML
    private void editarcategoria(ActionEvent event) {
    }
    
}
