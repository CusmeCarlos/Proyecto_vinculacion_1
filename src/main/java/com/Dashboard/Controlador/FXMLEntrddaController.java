/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.EntradaDetallada;
import com.Modelo.Producto;
import com.Modelo.Proveedor;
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
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLEntrddaController implements Initializable {

    @FXML
    private ComboBox<?> cbox_filtrarpor;
    @FXML
    private TableView<Proveedor> table_listadeProveedores;
    @FXML
    private TableColumn<Proveedor, String> colum_nombre;
    @FXML
    private TableColumn<Proveedor, String> colum_correo;
    @FXML
    private TableColumn<Proveedor, String> colum_telefono;
    @FXML
    private TableColumn<Proveedor, String> colum_ubicacion;
    @FXML
    private Button btn_eliminar;
    @FXML
    private Button btn_editar;
    @FXML
    private TextField txt_nombre;
    @FXML
    private TextField txt_correo;
    @FXML
    private TextField txt_telefono;
    @FXML
    private TextField txt_ubicacion;
    @FXML
    private ComboBox<?> cbox_estadoP;
    @FXML
    private Button btn_AgregarProveedor;
    @FXML
    private ComboBox<?> cboxEntrada_filtrar_por;
    @FXML
    private TableView<EntradaDetallada> table_ListaEntradas;
    @FXML
    private TableColumn<EntradaDetallada, String> colum_proveedor;
    @FXML
    private TableColumn<EntradaDetallada, String> colum_producto;
    @FXML
    private TableColumn<EntradaDetallada, Integer> colum_cantidad;
    @FXML
    private TableColumn<EntradaDetallada, Double> colum_precio;
    @FXML
    private TableColumn<EntradaDetallada, Double> colum_iva;
    @FXML
    private Button btn_eliminarEntradas;
    @FXML
    private Button btn_editarEntrada;
    @FXML
    private ComboBox<Proveedor> cbox_proveedor;
    @FXML
    private ComboBox<Producto> cbox_producto;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private TextField txt_precio;
    @FXML
    private TextField txt_iva;
    @FXML
    private ComboBox<String> cbox_estado;
    @FXML
    private Button btn_AgregarEntrada;

    private int idUsuario;

    private int estado;

    private int id_proovedor;

    private int id_producto;
    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
    @FXML
    private Tab List_Proveedores;
    @FXML
    private TableColumn<?, ?> colum_num;
    @FXML
    private Tab Agg_Proveedor;
    @FXML
    private Tab tab1;
    @FXML
    private Tab lista_entradas_tab;
    @FXML
    private Tab Agregar_Entrada;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txt_cantidad.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*")) {
                txt_cantidad.setText(oldText); // Solo números enteros
            }
        });

        txt_precio.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*(\\.\\d{0,2})?")) {
                txt_precio.setText(oldText); // Máximo dos decimales
            }
        });

        txt_iva.textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.matches("\\d*(\\.\\d{0,2})?")) {
                txt_iva.setText(oldText); // Máximo dos decimales
            }
        });

        colum_proveedor.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colum_cantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colum_iva.setCellValueFactory(new PropertyValueFactory<>("iva"));

        colum_nombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colum_correo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        colum_telefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colum_ubicacion.setCellValueFactory(new PropertyValueFactory<>("ubicacion"));

        cargarusuarioId();
        cargarinformaciondetablaEntradas(idUsuario);
        cargarinformaciondetablaProovedores(idUsuario);
        cargarComboBoxProveedores();
        cargarComboBoxProductos();
        cargarComboBoxEstado();

    }

    @FXML
    private void acc_cbox_filtrarpor(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_estadoP(ActionEvent event) {
    }

    @FXML
    private void acc_btn_AgregarProveedor(ActionEvent event) {
    }

    @FXML
    private void acc_cboxEntrada_filtrar_por(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminarEntradas(ActionEvent event) {
    }

    @FXML
    private void acc_btn_editarEntrada(ActionEvent event) {
    }

    @FXML
    private void acc_cbox_proveedor(ActionEvent event) {
        try {
            Proveedor proveedorSeleccionado = cbox_proveedor.getSelectionModel().getSelectedItem();
            if (proveedorSeleccionado != null) {
                int idProveedor = proveedorSeleccionado.getIdProveedor();
                id_proovedor = idProveedor;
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
    private void acc_cbox_estado(ActionEvent event) {
        String estadoSeleccionado = cbox_estado.getSelectionModel().getSelectedItem();
        int estadoact = "Activo".equals(estadoSeleccionado) ? 1 : 0;
        estado = estadoact;
    }

    @FXML
    private void acc_btn_AgregarEntrada(ActionEvent event) {
        try {

        } catch (Exception e) {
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

    private void cargarinformaciondetablaEntradas(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<EntradaDetallada> lista = com.Modelo.UsuariosDetallados.getEntradasPorUsuario(conn, idUsuarioActual);
                ObservableList<EntradaDetallada> data = FXCollections.observableArrayList(lista);
                table_ListaEntradas.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarinformaciondetablaProovedores(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<Proveedor> lista = com.Modelo.Proveedor.getAll(conn, idUsuario);
                ObservableList<Proveedor> data = FXCollections.observableArrayList(lista);
                table_listadeProveedores.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarComboBoxProveedores() {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<Proveedor> lista = Proveedor.getAll(conn, idUsuario);
                ObservableList<Proveedor> data = FXCollections.observableArrayList(lista);
                cbox_proveedor.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
}















