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
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author Ariana
 */
public class ProductosController implements Initializable {

    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private Tab tab1;
    @FXML
    private ComboBox<?> selec_estado;
    @FXML
    private Tab Agregar_Producto;
    @FXML
    private ImageView img_usuario;
    @FXML
    private TextField ingrese_nom_usuario;
    @FXML
    private TextField ingrese_apell_usuario;
    @FXML
    private TextField ingrese_correo;
    @FXML
    private TextField ingrese_telefono;
    @FXML
    private TextField ingrese_usuario;
    @FXML
    private TextField ingrese_contraseña;
    @FXML
    private Button btn_editar_perfil;
    @FXML
    private ListView<?> List_usuarios;
    @FXML
    private TextField ingrese_nuevam_contraseña;
    @FXML
    private Button btn_agg_usuario;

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
