/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.SalidaDetallada;
import com.Modelo.Producto;
import com.Modelo.TipoDestino;
import java.sql.Connection;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLSalidaController implements Initializable {

    @FXML
    private ComboBox<?> cbox_filtrar_por;
    @FXML
    private TableView<SalidaDetallada> table_Lista_de_salidas;
    @FXML
    private TableColumn<SalidaDetallada, Integer> colum_num;
    @FXML
    private TableColumn<SalidaDetallada, String> colum_destino;
    @FXML
    private TableColumn<SalidaDetallada, String> colum_producto;
    @FXML
    private TableColumn<SalidaDetallada, Integer> colum_cantidad;
    @FXML
    private TableColumn<SalidaDetallada, Double> colum_precio;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private TextField txt_tipo;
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
    private Button btn_agregar_tipo;
    @FXML
    private TextField txt_precio;
    @FXML
    private ComboBox<String> cbox_estado;
    private int estado;
    @FXML
    private Button btn_agregar_salida;


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        cargarComboBoxProductos();
        cargarComboBoxEstado();
        cargarComboBoxDestino();
        cargarusuarioId();
        cargarinformaciondetablaSalida(idUsuario);
        
        
        colum_num.setCellValueFactory(new PropertyValueFactory<>("num"));
        colum_destino.setCellValueFactory(new PropertyValueFactory<>("nombreDestino"));
        colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colum_cantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
         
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
    private void acc_cbox_filtrar_por(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
    }

    @FXML
    private void acc_txt_tipo(ActionEvent event) {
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
            Producto ProductoSeleccionado = cbox_producto.getSelectionModel().getSelectedItem();
            if (ProductoSeleccionado != null) {
                int idProducto = ProductoSeleccionado.getIdProducto();
                id_producto = idProducto;
                System.out.println(id_producto);
            }
        } catch (Exception e) {
        }
    }

    @FXML
    private void acc_txt_cantidad(ActionEvent event) {
    }

    @FXML
    private void acc_btn_agregar_tipo(ActionEvent event) {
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
    private void acc_btn_agregar_salida(ActionEvent event) {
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
    
    
        private void cargarinformaciondetablaSalida(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<SalidaDetallada> lista = com.Modelo.UsuariosDetallados.getSalidasPorUsuario(conn, idUsuarioActual);
                ObservableList<SalidaDetallada> data = FXCollections.observableArrayList(lista);
                table_Lista_de_salidas.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
