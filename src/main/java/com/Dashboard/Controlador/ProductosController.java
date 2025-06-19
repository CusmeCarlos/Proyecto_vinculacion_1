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
    private View view;
    @FXML
    private TextField Buscar;
    @FXML
    private Label Usuarios;
    @FXML
    private Button conf;
    @FXML
    private Button btn_usua;
    @FXML
    private ImageView usuario;
    @FXML
    private Button btn_salidas;
    @FXML
    private Button btn_Entradas;
    @FXML
    private Button btn_Inicio;
    @FXML
    private Button btn_Productos;
    @FXML
    private Button btn_Locales;
    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
    @FXML
    private TableView<?> list_cate;
    @FXML
    private TableColumn<?, ?> colum_cate;
    @FXML
    private TableColumn<?, ?> colum_material;
    @FXML
    private TableColumn<?, ?> colum_desc;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private TextField ingrese_nom_cat;
    @FXML
    private Button btn_Agg_Cate;
    @FXML
    private ComboBox<?> selec_cate;
    @FXML
    private TextField ingrese_nom_mater;
    @FXML
    private Button btn_agg_mater;
    @FXML
    private Tab tab1;
    @FXML
    private Tab lista_tab;
    @FXML
    private ComboBox<?> select_friltro;
    @FXML
    private ListView<?> Listaa;
    @FXML
    private Tab Agregar_tab;
    @FXML
    private TextField ingrese_nom;
    @FXML
    private TextField ingrese_precioUni;
    @FXML
    private TextField ingrese_precio;
    @FXML
    private TextField ingrese_stock;
    @FXML
    private ComboBox<?> seleccion_material;
    @FXML
    private TextField ingrese_iva;
    @FXML
    private TextField ingrese_precioiNICIAL;
    @FXML
    private ComboBox<?> selec_estado;
    @FXML
    private Button btn_agg_produt;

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

    @FXML
    private void eliminarmaterial(ActionEvent event) {
    }

    @FXML
    private void editarmaterial(ActionEvent event) {
    }
    
}
