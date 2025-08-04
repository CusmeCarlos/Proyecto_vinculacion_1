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
    private Tab tab1;
    @FXML
    private Tab List_Material;
    @FXML
    private TableView<?> tabla_lis_categoria;
    @FXML
    private TableColumn<?, ?> colum_categoria;
    @FXML
    private TableView<?> tabla_tipo_material;
    @FXML
    private TableColumn<?, ?> colum_material;
    @FXML
    private TableColumn<?, ?> colum_desc;
    @FXML
    private Button btn_eliminar1;
    @FXML
    private Button btn_editar1;
    @FXML
    private Tab Agg_Categoria_material;
    @FXML
    private TextField ingrese_nom_puesto;
    @FXML
    private Button btn_Agg_Cate;
    @FXML
    private ComboBox<?> selec_tipo_puesto;
    @FXML
    private TextField ingrese_descripcion;
    @FXML
    private Button btn_agg_mater;
    @FXML
    private Tab lista_tab;
    @FXML
    private ComboBox<?> filtrar_Producto;
    @FXML
    private TableColumn<?, ?> colum_producto;
    @FXML
    private TableColumn<?, ?> colum_precio_u;
    @FXML
    private TableColumn<?, ?> colum_precio;
    @FXML
    private TableColumn<?, ?> colum_stock;
    @FXML
    private TableColumn<?, ?> colum_iva;
    @FXML
    private TableColumn<?, ?> colum_precio_i;
    @FXML
    private Tab Agregar_Producto;
    @FXML
    private TextField ingrese_nom;
    @FXML
    private TextField ingrese_precioUni;
    @FXML
    private TextField ingrese_precio_base;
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
    private Button btn_agg_producto;
    @FXML
    private TableColumn<?, ?> colum_num_categoria;
    @FXML
    private Button btn_eliminar_categoria;
    @FXML
    private Button btn_editar_categoria;
    @FXML
    private TableColumn<?, ?> colum_num_material;
    @FXML
    private TableView<?> table_Lista_de_productos;
    @FXML
    private TableColumn<?, ?> colum_num_producto;
    @FXML
    private Button btn_eliminar_producto;
    @FXML
    private Button btn_editar_producto;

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
