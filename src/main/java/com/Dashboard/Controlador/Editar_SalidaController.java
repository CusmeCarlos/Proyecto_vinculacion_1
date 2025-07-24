/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.Producto;
import com.Modelo.TipoDestino;
import java.net.URL;
import java.sql.Connection;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Ariana
 */
public class Editar_SalidaController implements Initializable {

    @FXML
    private ComboBox<TipoDestino> cbox_destino;
       private int id_destino;
    private int idUsuario;
    @FXML
    private ComboBox<Producto> cbox_producto;
    private int id_producto;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private TextField txt_precio;
    @FXML
    private ComboBox<String> cbox_estado;
    private int estado;
    @FXML
    private Button btn_cancelar;
    @FXML
    private Button btn_actualizar;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarComboBoxProductos();
        cargarComboBoxEstado();
        cargarComboBoxDestino();
        cargarusuarioId();
        
        
         txt_cantidad.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*")) {
                txt_cantidad.setText(oldText);
            }
        });

        txt_precio.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*(\\.\\d{0,2})?")) {
                txt_precio.setText(oldText); 
            }
        });
    }    

    @FXML
    private void acc_cbox_destino(ActionEvent event) {
                try {
            TipoDestino DestinoSeleccionado = cbox_destino.getSelectionModel().getSelectedItem();
            if (DestinoSeleccionado != null) {
                int idDestino = DestinoSeleccionado.getIdDestino();
                id_destino = idDestino;
                System.out.println(id_destino);
            }
        } catch (Exception e) {
        }
    }

    @FXML
    private void acc_cbox_producto(ActionEvent event) {
                try {
            TipoDestino DestinoSeleccionado = cbox_destino.getSelectionModel().getSelectedItem();
            if (DestinoSeleccionado != null) {
                int idDestino = DestinoSeleccionado.getIdDestino();
                id_destino = idDestino;
                System.out.println(id_destino);
            }
        } catch (Exception e) {
        }        
    }

    @FXML
    private void acc_txt_cantidad(ActionEvent event) {
        
    }

    @FXML
    private void acc_txt_precio(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estado(ActionEvent event) {
        String estadoSeleccionado = cbox_estado.getSelectionModel().getSelectedItem();
        int estadoact = "Activo".equals(estadoSeleccionado) ? 1 : 0;
        estado = estadoact;
              
    }

    @FXML
    private void acc_btn_cancelar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_actualizar(ActionEvent event) {
    }
    
    
    
    
        private void cargarComboBoxProductos() {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<Producto> lista = Producto.getAll(conn);
                ObservableList<Producto> data = FXCollections.observableArrayList(lista);
                cbox_producto.setItems(data);                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        
    private void cargarComboBoxEstado() {
        ObservableList<String> estados = FXCollections.observableArrayList("Activo", "Inactivo");
        cbox_estado.setItems(estados);
    }        
        
        private void cargarComboBoxDestino() {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<TipoDestino> lista = TipoDestino.getAll(conn);
                ObservableList<TipoDestino> data = FXCollections.observableArrayList(lista);
                cbox_destino.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }  

    private void cargarusuarioId() {
        try {
            Connection conn = com.Database.Servicio_Conexion.conectar();
            if (conn != null) {
                idUsuario = com.Modelo.UsuariosDetallados.getUsuarioSesion().getIdUsuario();
            } else {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
