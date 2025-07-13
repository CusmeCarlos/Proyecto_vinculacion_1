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
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLConfiguracionesController implements Initializable {

    @FXML
    private View primary;
    @FXML
    private Button btn_editarUsuario;
    @FXML
    private Button btn_cerrarSesion;
    @FXML
    private Button btn_ActivarModoOscuro;
    @FXML
    private MenuButton btn_temaDeLaApp;
    @FXML
    private MenuItem item_tema1;
    @FXML
    private MenuItem item_tema2;
    @FXML
    private Button btn_Talkback;
    @FXML
    private MenuButton btn_TamanoTexto;
    @FXML
    private MenuItem item_textopequeno;
    @FXML
    private MenuItem item_textomediano;
    @FXML
    private MenuItem item_textogrande;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void acc_btn_editarUsuario(ActionEvent event) {
    }

    @FXML
    private void acc_btn_cerrarSesion(ActionEvent event) {
    }

    @FXML
    private void acc_btn_ActivarModoOscuro(ActionEvent event) {
    }

    @FXML
    private void acc_btn_temaDeLaApp(ActionEvent event) {
    }

    @FXML
    private void acc_btn_Talkback(ActionEvent event) {
    }

    @FXML
    private void acc_btn_TamanoTexto(ActionEvent event) {
    }
    
}
