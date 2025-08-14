/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.DetalleEntrada;
import com.Modelo.EntradaDetallada;
import com.Modelo.Producto;
import com.Modelo.ProductosDetallados;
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
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLEntrddaController implements Initializable {

    @FXML
    private ComboBox<String> cbox_filtrarpor;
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
    private ComboBox<String> cbox_estadoP;
    @FXML
    private Button btn_AgregarProveedor;
    @FXML
    private ComboBox<String> cboxEntrada_filtrar_por;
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

    private List<Proveedor> listaProveedoresCompleta;
    private List<EntradaDetallada> listaEntradasCompleta;
    @FXML
    private Tab TabAgregarProveedor;
    @FXML
    private Tab TabAgregarEntrada;
    @FXML
    private TabPane TabProveedor;
    @FXML
    private Tab TabListaProveedor;
    @FXML
    private TabPane TabEntrada;

    private Proveedor proveedorEnEdicion = null;
    private EntradaDetallada EntradaEnEdicion = null;

    @FXML
    private TabPane tab_pane;
    @FXML
    private Tab tab0;
    @FXML
    private TableColumn<?, ?> colum_num;
    @FXML
    private Tab tab1;
    @FXML
    private Tab lista_entradas_tab;
    @FXML
    private TableColumn<?, ?> colum_nume;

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

        cbox_filtrarpor.setItems(FXCollections.observableArrayList("Todos", "Activos", "Inactivos"));
        cbox_filtrarpor.getSelectionModel().select("Activos"); // opción por defecto

        cboxEntrada_filtrar_por.setItems(FXCollections.observableArrayList("Todos", "Activos", "Inactivos"));
        cboxEntrada_filtrar_por.getSelectionModel().select("Activos");

        colum_nume.setCellValueFactory(new PropertyValueFactory<>("idEntrada"));
        colum_proveedor.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colum_cantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colum_iva.setCellValueFactory(new PropertyValueFactory<>("iva"));

        colum_num.setCellValueFactory(new PropertyValueFactory<>("idProveedor"));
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

        /*table_listadeProveedores.setEditable(false);

        colum_nombre.setCellFactory(TextFieldTableCell.forTableColumn());
        colum_nombre.setOnEditCommit(event -> {
            Proveedor p = event.getRowValue();
            p.setNombre(event.getNewValue());
        });

        colum_correo.setCellFactory(TextFieldTableCell.forTableColumn());
        colum_correo.setOnEditCommit(event -> {
            Proveedor p = event.getRowValue();
            p.setCorreo(event.getNewValue());
        });

        colum_telefono.setCellFactory(TextFieldTableCell.forTableColumn());
        colum_telefono.setOnEditCommit(event -> {
            Proveedor p = event.getRowValue();
            p.setTelefono(event.getNewValue());
        });

        colum_ubicacion.setCellFactory(TextFieldTableCell.forTableColumn());
        colum_ubicacion.setOnEditCommit(event -> {
            Proveedor p = event.getRowValue();
            p.setUbicacion(event.getNewValue());
        });*/
    }

    @FXML
    private void acc_cbox_filtrarpor(ActionEvent event) {
        aplicarFiltroProveedores();
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
        Proveedor proveedorSeleccionado = table_listadeProveedores.getSelectionModel().getSelectedItem();
        if (proveedorSeleccionado != null) {
            try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                // Cambiar el estado
                int nuevoEstado = (proveedorSeleccionado.getEstado() == 1) ? 0 : 1;
                proveedorSeleccionado.setEstado(nuevoEstado);

                // Usar el método update del modelo
                proveedorSeleccionado.update(conn);

                // Refrescar la tabla
                aplicarFiltroProveedores();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {

        Proveedor proveedorSeleccionado = table_listadeProveedores.getSelectionModel().getSelectedItem();

        if (proveedorSeleccionado != null) {
            // Guardamos el proveedor en edición
            proveedorEnEdicion = proveedorSeleccionado;

            // Rellenamos los campos
            txt_nombre.setText(proveedorSeleccionado.getNombre());
            txt_correo.setText(proveedorSeleccionado.getCorreo());
            txt_telefono.setText(proveedorSeleccionado.getTelefono());
            txt_ubicacion.setText(proveedorSeleccionado.getUbicacion());
            cbox_estadoP.setValue(proveedorSeleccionado.getEstado() == 1 ? "Activo" : "Inactivo");

            // Cambiamos al tab de agregar proveedor
            TabProveedor.getSelectionModel().select(TabAgregarProveedor);
        }

        /*if (btn_editar.getText().equals("Editar")) {
            table_listadeProveedores.setEditable(true);
            btn_editar.setText("Guardar");
        } else {
            try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                for (Proveedor proveedor : table_listadeProveedores.getItems()) {
                    proveedor.update(conn);
                }
                table_listadeProveedores.refresh();
                aplicarFiltroProveedores(); // refresca con los datos nuevos
                btn_editar.setText("Editar");
                table_listadeProveedores.setEditable(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }*/
    }

    @FXML
    private void acc_cbox_estadoP(ActionEvent event) {
        String estadoSeleccionado = cbox_estadoP.getSelectionModel().getSelectedItem();
        int estadoact = "Activo".equals(estadoSeleccionado) ? 1 : 0;
        estado = estadoact;
    }

    @FXML
    private void acc_btn_AgregarProveedor(ActionEvent event) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                String nombre = txt_nombre.getText();
                String correo = txt_correo.getText();
                String telefono = txt_telefono.getText();
                String ubicacion = txt_ubicacion.getText();
                String estadoSeleccionado = cbox_estadoP.getValue();
                int estado = "Activo".equals(estadoSeleccionado) ? 1 : 0;

                if (proveedorYaExiste(nombre, correo, telefono, ubicacion, proveedorEnEdicion)) {
                    mostrarAlerta("Ya existe un proveedor con esos mismos datos.");
                    if (proveedorEnEdicion != null) {
                        finalizarEdicionProveedor();
                    }
                    return;
                }

                if (proveedorEnEdicion == null) {
                    // Insertar nuevo proveedor
                    Proveedor nuevo = new Proveedor();
                    nuevo.setNombre(nombre);
                    nuevo.setCorreo(correo);
                    nuevo.setTelefono(telefono);
                    nuevo.setUbicacion(ubicacion);
                    nuevo.setEstado(estado);
                    nuevo.setId_usuario(idUsuario);

                    nuevo.save(conn);
                    listaProveedoresCompleta.add(nuevo);
                } else {
                    // Actualizar proveedor existente
                    proveedorEnEdicion.setNombre(nombre);
                    proveedorEnEdicion.setCorreo(correo);
                    proveedorEnEdicion.setTelefono(telefono);
                    proveedorEnEdicion.setUbicacion(ubicacion);
                    proveedorEnEdicion.setEstado(estado);

                    proveedorEnEdicion.update(conn);
                }

                finalizarEdicionProveedor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_cboxEntrada_filtrar_por(ActionEvent event) {
        aplicarFiltroEntradas();
    }

    @FXML
    private void acc_btn_eliminarEntradas(ActionEvent event) {
        EntradaDetallada entradaSeleccionada = table_ListaEntradas.getSelectionModel().getSelectedItem();

        if (entradaSeleccionada != null) {
            try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                int idDetalle = entradaSeleccionada.getIdDetalle();

                // 1. Obtener el detalle existente
                DetalleEntrada detalle = DetalleEntrada.getById(conn, idDetalle);

                if (detalle != null) {
                    // 2. Cambiar el estado (por ejemplo, 0 para desactivar)
                    int nuevoEstado = (detalle.getEstado() == 1) ? 0 : 1;
                    detalle.setEstado(nuevoEstado);
                    // 3. Guardar los cambios usando el método update()
                    detalle.update(conn);

                    cargarinformaciondetablaEntradas(idUsuario);
                } else {
                    System.out.println("No se encontró el detalle con ID: " + idDetalle);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void acc_btn_editarEntrada(ActionEvent event) {
        try {
            EntradaDetallada entradaseleccionada = table_ListaEntradas.getSelectionModel().getSelectedItem();

            if (entradaseleccionada != null) {
                // Guardamos el proveedor en edición
                EntradaEnEdicion = entradaseleccionada;

                // Rellenamos los campos
                txt_cantidad.setText(String.valueOf(EntradaEnEdicion.getCantidad()));
                txt_precio.setText(String.valueOf(EntradaEnEdicion.getPrecio()));
                txt_iva.setText(String.valueOf(EntradaEnEdicion.getIva()));
                if (EntradaEnEdicion.getIdProveedor() != 0) {
                    int idProveedor = entradaseleccionada.getIdProveedor();
                    Proveedor nombreproovedor = this.buscarproveedoresporID(idProveedor);
                    cbox_proveedor.setValue(nombreproovedor);
                }
                if (EntradaEnEdicion.getIdProducto() != 0) {
                    int idProducto = entradaseleccionada.getIdProducto();
                    ProductosDetallados nombreproducto = this.buscarproductoporID(idProducto);
                    cbox_producto.setValue(nombreproducto);
                }

                cbox_estadoP.setValue(entradaseleccionada.getEstado() == 1 ? "Activo" : "Inactivo");
                TabEntrada.getSelectionModel().select(TabAgregarEntrada);
            }
        } catch (Exception e) {
        }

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
                listaEntradasCompleta = com.Modelo.UsuariosDetallados.getEntradasPorUsuario(conn, idUsuarioActual);
                aplicarFiltroEntradas();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarinformaciondetablaProovedores(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                listaProveedoresCompleta = com.Modelo.Proveedor.getAll(conn, idUsuarioActual);
                aplicarFiltroProveedores();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Proveedor buscarproveedoresporID(int idProveedor) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                Proveedor proveedor = Proveedor.getById(conn, idProveedor); // Devuelve un solo proveedor

                if (proveedor != null && proveedor.getEstado() == 1) {
                    cbox_proveedor.setItems(FXCollections.observableArrayList(proveedor));
                    return proveedor;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private ProductosDetallados buscarproductoporID(int idProducto) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                ProductosDetallados producto = ProductosDetallados.getProductoDetalladoPorId(conn, idProducto); // Devuelve un solo proveedor

                if (producto != null) {
                    cbox_producto.setItems(FXCollections.observableArrayList(producto));
                    return producto;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private void cargarComboBoxProveedores() {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<Proveedor> lista = Proveedor.getAll(conn, idUsuario)
                        .stream()
                        .filter(p -> p.getEstado() == 1)
                        .collect(java.util.stream.Collectors.toList());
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
                List<Producto> lista = Producto.getAll(conn)
                        .stream()
                        .filter(p -> p.getEstado() == 1)
                        .collect(java.util.stream.Collectors.toList());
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
        cbox_estadoP.setItems(estados);
    }

    private void aplicarFiltroProveedores() {
        String filtro = (String) cbox_filtrarpor.getSelectionModel().getSelectedItem();
        List<Proveedor> filtrada;

        if (filtro == null) {
            filtrada = listaProveedoresCompleta;
        } else {
            switch (filtro) {
                case "Activos":
                    filtrada = listaProveedoresCompleta.stream()
                            .filter(p -> p.getEstado() == 1)
                            .collect(java.util.stream.Collectors.toList());
                    break;
                case "Inactivos":
                    filtrada = listaProveedoresCompleta.stream()
                            .filter(p -> p.getEstado() == 0)
                            .collect(java.util.stream.Collectors.toList());
                    break;
                default:
                    filtrada = listaProveedoresCompleta;
                    break;
            }
        }

        table_listadeProveedores.setItems(FXCollections.observableArrayList(filtrada));
        cargarComboBoxProveedores();
    }

    private void aplicarFiltroEntradas() {
        String filtro = (String) cboxEntrada_filtrar_por.getSelectionModel().getSelectedItem();
        List<EntradaDetallada> filtrada;

        if (filtro == null) {
            filtrada = listaEntradasCompleta;
        } else {
            switch (filtro) {
                case "Activos":
                    filtrada = listaEntradasCompleta.stream()
                            .filter(e -> e.getEstado() == 1)
                            .collect(java.util.stream.Collectors.toList());
                    break;
                case "Inactivos":
                    filtrada = listaEntradasCompleta.stream()
                            .filter(e -> e.getEstado() == 0)
                            .collect(java.util.stream.Collectors.toList());
                    break;
                default:
                    filtrada = listaEntradasCompleta;
                    break;
            }
        }

        table_ListaEntradas.setItems(FXCollections.observableArrayList(filtrada));
    }

    private void limpiarFormularioProveedor() {
        txt_nombre.clear();
        txt_correo.clear();
        txt_telefono.clear();
        txt_ubicacion.clear();
        cbox_estadoP.getSelectionModel().clearSelection();
    }

    private boolean proveedorYaExiste(String nombre, String correo, String telefono, String ubicacion, Proveedor actual) {
        return listaProveedoresCompleta.stream().anyMatch(p
                -> p.getNombre().equalsIgnoreCase(nombre)
                && p.getCorreo().equalsIgnoreCase(correo)
                && p.getTelefono().equalsIgnoreCase(telefono)
                && p.getUbicacion().equalsIgnoreCase(ubicacion)
                && (actual == null || p.getIdProveedor() != actual.getIdProveedor()) // ignorar si es el mismo proveedor
        );
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void finalizarEdicionProveedor() {
        // Limpiar y actualizar
        cargarinformaciondetablaProovedores(idUsuario);
        aplicarFiltroProveedores();
        limpiarFormularioProveedor();
        proveedorEnEdicion = null;

        // Volver al tab de lista
        TabProveedor.getSelectionModel().select(TabListaProveedor);
    }

}
