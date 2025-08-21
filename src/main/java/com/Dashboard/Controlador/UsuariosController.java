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
public class UsuariosController implements Initializable {

    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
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
    private Tab tab1;
    @FXML
    private Tab List_Usuarios;
    @FXML
    private ComboBox<?> cbox_filtrar_usuarios;
    @FXML
    private TableView<?> table_listadeUsuarios;
    @FXML
    private TableColumn<?, ?> colum_num;
    @FXML
    private TableColumn<?, ?> colum_nombre;
    @FXML
    private TableColumn<?, ?> colum_apellido;
    @FXML
    private TableColumn<?, ?> colum_usuario;
    @FXML
    private TableColumn<?, ?> colum_correo;
    @FXML
    private TableColumn<?, ?> colum_estado;
    @FXML
    private Button btn_eliminar_usuario;
    @FXML
    private Button btn_editar_usuario;
    @FXML
    private Tab Agg_Usuario;
    @FXML
    private TextField txt_nombre_usuario;
    @FXML
    private TextField txt_apellido_usuario;
    @FXML
    private TextField txt_correo_usuario;
    @FXML
    private TextField txt_telefono_usuario;
    @FXML
    private TextField txt_usuario;
    @FXML
    private TextField txt_contrasena;
    @FXML
    private TextField txt_confirmar_contrasena;
    @FXML
    private ComboBox<?> cbox_estado_usuario;
    @FXML
    private Button btn_AgregarUsuario;
    @FXML
    private TabPane tab_pane2;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void acc_cbox_filtrar_usuarios(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar_usuario(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar_usuario(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estado_usuario(ActionEvent event) {
    }

    @FXML
    private void acc_btn_AgregarUsuario(ActionEvent event) {
    }
    
}
