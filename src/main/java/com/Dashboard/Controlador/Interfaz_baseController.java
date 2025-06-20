/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.gluonhq.charm.glisten.control.BottomNavigationButton;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

/**
 * FXML Controller class
 *
 * @author DarkosLaptop
 */
public class Interfaz_baseController implements Initializable {

    @FXML
    private Label label_nombrepagina;
    @FXML
    private Button btn_usuario;
    @FXML
    private ImageView btn_ajustes;
    @FXML
    private Button btn_buscar;
    @FXML
    private TextField txt_buscar;
    @FXML
    private Button btn_ventana1;
    @FXML
    private Button btn_ventana2;
    @FXML
    private BottomNavigationButton btn_salidas;
    @FXML
    private BottomNavigationButton btn_entradas;
    @FXML
    private BottomNavigationButton btn_inicio;
    @FXML
    private BottomNavigationButton btn_productos;
    @FXML
    private BottomNavigationButton btn_locales;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
