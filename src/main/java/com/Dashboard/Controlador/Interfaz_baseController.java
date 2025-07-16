/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.gluonhq.charm.glisten.control.BottomNavigationButton;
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
