/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Modelo.DetalleSalida;
import com.Modelo.SalidaDetallada;
import com.Modelo.Producto;
import com.Modelo.Salida;
import com.Modelo.TipoDestino;
import java.io.IOException;
import java.sql.Connection;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate; // Importar LocalDate
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLSalidaController implements Initializable {

    @FXML
    private ComboBox<String> cbox_filtrar_por;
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
    
    private int totalRegistros = 0; //
    private String filtroActual = "Recientes"; // Variable para rastrear el filtro actual
    @FXML
    private Button btn_cancelar;

    @FXML
    private TabPane tab_pane; // Asegúrate de que este fx:id esté en tu FXML
    @FXML
    private Tab lista_salidas_tab; // Asegúrate de que este fx:id esté en tu FXML
    @FXML
    private Tab agregar_salida_tab; // Asegúrate de que este fx:id esté en tu FXML


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        cargarComboBoxProductos();
        cargarComboBoxEstado();
        cargarComboBoxDestino();
        cargarusuarioId();
        
        cargarTotalRegistros();
        cargarinformaciondetablaSalidaConReajuste(idUsuario);
        
        configurarComboBoxFiltro();
        
     
        // NUMERACIÓN FIJA: Usar la propiedad numeroVisual del objeto
        colum_num.setCellValueFactory(new PropertyValueFactory<>("numeroVisual"));
        colum_destino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colum_cantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
        // Listener para actualizar numeración cuando cambien los datos
        table_Lista_de_salidas.getItems().addListener((javafx.collections.ListChangeListener.Change<? extends SalidaDetallada> change) -> {
        table_Lista_de_salidas.refresh(); // Refrescar numeración
        }); 
        
        // Solo para refrescar si es necesario
        table_Lista_de_salidas.getItems().addListener((javafx.collections.ListChangeListener.Change<? extends SalidaDetallada> change) -> {
        table_Lista_de_salidas.refresh(); 
        });
        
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
        
    // listener para cambiar el texto del botón dinámicamente

    table_Lista_de_salidas.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
    actualizarTextoBotones();
    });
    }

    private SalidaDetallada salidaEnEdicion; // Para almacenar la salida que se está editando
    private boolean modoEdicion = false; // Para saber si estamos en modo edición

    //Actualizar texto de botones
    private void actualizarTextoBotones() {
        if ("Eliminados".equals(filtroActual)) {
            btn_eliminar.setText("Restaurar");
        } else {
            btn_eliminar.setText("Eliminar");
        }
    }
    
    //Configurarcion de combobox filtros
    private void configurarComboBoxFiltro() {
        ObservableList<String> opcionesFiltro = FXCollections.observableArrayList(
            "Recientes", // 
            "Todos", 
            "Eliminados"
        );
        cbox_filtrar_por.setItems(opcionesFiltro);
        cbox_filtrar_por.getSelectionModel().select("Recientes"); // Seleccionar "Recientes" por defecto
        filtroActual = "Recientes"; // Cambiar variable inicial
    }   
    
    @FXML
    private void acc_cbox_filtrar_por(ActionEvent event) {
        String filtroSeleccionado = cbox_filtrar_por.getSelectionModel().getSelectedItem();
        if (filtroSeleccionado != null) {
            filtroActual = filtroSeleccionado;
            
            // Recargar la tabla según el filtro seleccionado
            switch (filtroSeleccionado) {
                case "Recientes":
                    // Cargar últimos 20 registros activos (vista inicial)
                    cargarinformaciondetablaSalidaConReajuste(idUsuario);
                    configurarBotonesParaTodos();
                    break;
                    
                case "Todos":
                    // Cargar TODOS los registros ACTIVOS (sin límite)
                    cargarTodasLasSalidasActivasConReajuste(idUsuario);
                    configurarBotonesParaTodos();
                    break;
                    
                case "Eliminados":
                    // Cargar TODOS los registros ELIMINADOS
                    cargarTodasLasSalidasEliminadasConReajuste(idUsuario);
                    configurarBotonesParaEliminados();
                    break;
            }
            
            // Actualizar texto de botones
            actualizarTextoBotones();
        }
    }
    
    //Regresar al filtro inicial después de agregar
    private void regresarAFiltroInicial() {
        // Cambiar el filtro a "Todos" y cargar últimos 20 activos
        filtroActual = "Recientes";
        cbox_filtrar_por.getSelectionModel().select("Recientes");
        
        // Cargar vista inicial (últimos 20 activos) - NO todos los registros
        cargarinformaciondetablaSalidaConReajuste(idUsuario);
        
        // Configurar botones para modo "Todos"
        configurarBotonesParaTodos();
        
        System.out.println("Regresando al filtro inicial después de agregar registro");
    }
    
    private void configurarBotonesParaTodos() {
        // En filtro "Todos": habilitar Editar y Eliminar
        btn_editar.setDisable(false);
        btn_eliminar.setDisable(false);
        btn_eliminar.setText("Eliminar");
    }

    private void configurarBotonesParaEliminados() {
        // En filtro "Eliminados": deshabilitar Editar, habilitar Restaurar
        btn_editar.setDisable(true);
        btn_eliminar.setDisable(false); // MANTENER HABILITADO para restaurar
        btn_eliminar.setText("Restaurar");
    }
    
    //Cargar TODAS las salidas activas (sin límite de 20)
    private void cargarTodasLasSalidasActivasConReajuste(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                // Obtener TODOS los registros ACTIVOS (estado = 1) - sin límite
                List<SalidaDetallada> lista = com.Modelo.UsuariosDetallados.getSalidasPorUsuario(conn, idUsuarioActual);
                
                // NUMERACIÓN CONSECUTIVA - SE REAJUSTA SIEMPRE
                for (int i = 0; i < lista.size(); i++) {
                    SalidaDetallada salida = lista.get(i);
                    salida.setNumeroVisual(lista.size() - i); // Siempre consecutivo: n, n-1, n-2...
                }
                
                ObservableList<SalidaDetallada> data = FXCollections.observableArrayList(lista);
                table_Lista_de_salidas.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    //Cargar TODAS las salidas eliminadas (sin límite de 20)
    private void cargarTodasLasSalidasEliminadasConReajuste(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                // Obtener TODOS los registros ELIMINADOS (estado = 0) - sin límite
                List<SalidaDetallada> lista = com.Modelo.UsuariosDetallados.getSalidasEliminadasPorUsuario(conn, idUsuarioActual);
                
                // NUMERACIÓN CONSECUTIVA - SE REAJUSTA SIEMPRE
                for (int i = 0; i < lista.size(); i++) {
                    SalidaDetallada salida = lista.get(i);
                    salida.setNumeroVisual(lista.size() - i); // Siempre consecutivo: n, n-1, n-2...
                }
                
                ObservableList<SalidaDetallada> data = FXCollections.observableArrayList(lista);
                table_Lista_de_salidas.setItems(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    

    // 7. MODIFICAR el método acc_btn_eliminar para cambiar texto del botón dinámicamente
    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
        SalidaDetallada salidaSeleccionada = table_Lista_de_salidas.getSelectionModel().getSelectedItem();

        if (salidaSeleccionada != null) {
            
            // Verificar si estamos en el filtro "Eliminados" para restaurar
            if ("Eliminados".equals(filtroActual)) {
                restaurarSalida(salidaSeleccionada);
                return;
            }
            
            // Código existente para eliminar (cuando filtro es "Todos")
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Eliminación");
            alert.setHeaderText("¿Está seguro de que desea eliminar esta salida?");
            alert.setContentText("Destino: " + salidaSeleccionada.getDestino() + 
                                "\nProducto: " + salidaSeleccionada.getNombreProducto() + 
                                "\nCantidad: " + salidaSeleccionada.getCantidad());

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                    if (conn != null) {
                        conn.setAutoCommit(false);

                        try {
                            // Eliminación lógica: cambiar estado a 0 en DetalleSalida
                            DetalleSalida detalle = new DetalleSalida();
                            detalle.setIdDetalle(salidaSeleccionada.getIdDetalle());
                            detalle.setIdSalida(salidaSeleccionada.getIdSalida());
                            detalle.setIdProd(salidaSeleccionada.getIdProducto());
                            detalle.setCant(salidaSeleccionada.getCantidad());
                            detalle.setPrecio(salidaSeleccionada.getPrecio());
                            detalle.setEstado(0); // Cambiar a eliminado
                            
                            detalle.update(conn); // Actualizar en lugar de eliminar

                            conn.commit();
                            mostrarAlerta("Éxito", "Salida eliminada correctamente.", Alert.AlertType.INFORMATION);
                            recargarTablaConReajuste();
                            limpiarCampos();
                        } catch (SQLException e) {
                            conn.rollback();
                            throw e;
                        } finally {
                            conn.setAutoCommit(true);
                        }
                    } else {
                        mostrarAlerta("Error", "No se pudo conectar a la base de datos.", Alert.AlertType.ERROR);
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                    mostrarAlerta("Error", "Error de base de datos al eliminar la salida: " + e.getMessage(), Alert.AlertType.ERROR);
                } catch (Exception e) {
                    e.printStackTrace();
                    mostrarAlerta("Error", "Error inesperado al eliminar la salida: " + e.getMessage(), Alert.AlertType.ERROR);
                }
            }
        }
    }

    //Restaurar salida eliminada
    private void restaurarSalida(SalidaDetallada salidaARestaurar) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Restauración");
        alert.setHeaderText("¿Está seguro de que desea restaurar esta salida?");
        alert.setContentText("Destino: " + salidaARestaurar.getDestino() + 
                            "\nProducto: " + salidaARestaurar.getNombreProducto() + 
                            "\nCantidad: " + salidaARestaurar.getCantidad());

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                if (conn != null) {
                    conn.setAutoCommit(false);

                    try {
                        // Restaurar: cambiar estado a 1 en DetalleSalida
                        DetalleSalida detalle = new DetalleSalida();
                        detalle.setIdDetalle(salidaARestaurar.getIdDetalle());
                        detalle.setIdSalida(salidaARestaurar.getIdSalida());
                        detalle.setIdProd(salidaARestaurar.getIdProducto());
                        detalle.setCant(salidaARestaurar.getCantidad());
                        detalle.setPrecio(salidaARestaurar.getPrecio());
                        detalle.setEstado(1); // Cambiar a activo
                        
                        detalle.update(conn);

                        conn.commit();
                        mostrarAlerta("Éxito", "Salida restaurada correctamente.", Alert.AlertType.INFORMATION);
                        
                        // Recargar la vista actual (eliminados)
                        cargarTodasLasSalidasEliminadasConReajuste(idUsuario);
                        
                    } catch (SQLException e) {
                        conn.rollback();
                        throw e;
                    } finally {
                        conn.setAutoCommit(true);
                    }
                } else {
                    mostrarAlerta("Error", "No se pudo conectar a la base de datos.", Alert.AlertType.ERROR);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                mostrarAlerta("Error", "Error de base de datos al restaurar la salida: " + e.getMessage(), Alert.AlertType.ERROR);
            } catch (Exception e) {
                e.printStackTrace();
                mostrarAlerta("Error", "Error inesperado al restaurar la salida: " + e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }
    
    public void recargarTablaConReajuste() {
        cargarTotalRegistros();
        
        // Recargar según el filtro actual
        switch (filtroActual) {
            case "Recientes":
                // Vista inicial: últimos 20 activos
                cargarinformaciondetablaSalidaConReajuste(idUsuario);
                break;
                
            case "Todos":
                // Todos los registros activos
                cargarTodasLasSalidasActivasConReajuste(idUsuario);
                break;
                
            case "Eliminados":
                // Todos los registros eliminados
                cargarTodasLasSalidasEliminadasConReajuste(idUsuario);
                break;
                
            default:
                // Fallback: vista inicial
                cargarinformaciondetablaSalidaConReajuste(idUsuario);
                break;
        }
        
        table_Lista_de_salidas.refresh();
    }
    
    

    @FXML
    private void acc_btn_editar(ActionEvent event) {
        System.out.println("Botón editar presionado"); // Debug 1
        SalidaDetallada salidaSeleccionada = table_Lista_de_salidas.getSelectionModel().getSelectedItem();
        System.out.println("Item seleccionado: " + (salidaSeleccionada != null ? salidaSeleccionada.toString() : "NULO")); // Debug 2
        
        if (salidaSeleccionada == null) {
            mostrarAlerta("Advertencia", "Por favor, seleccione una salida para editar.", Alert.AlertType.WARNING);
            return;
        }
        // Almacenar la salida en edición
        salidaEnEdicion = salidaSeleccionada;
        modoEdicion = true;

        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                // Obtener el TipoDestino completo
                TipoDestino destinoCompleto = TipoDestino.getById(conn, salidaEnEdicion.getIdDestino());
                
                // Obtener el Producto completo
                Producto productoCompleto = Producto.getById(conn, salidaEnEdicion.getIdProducto());
                
                // Rellenar los campos
                txt_cantidad.setText(String.valueOf(salidaEnEdicion.getCantidad()));
                txt_precio.setText(String.valueOf(salidaEnEdicion.getPrecio()));
                
                // Establecer valores en los ComboBox usando los objetos completos
                cbox_destino.setValue(destinoCompleto);
                cbox_producto.setValue(productoCompleto);
                
                // Cambiar el texto del botón a "Actualizar"
                btn_agregar_salida.setText("Actualizar Salida");
                btn_cancelar.setVisible(true); // Hacer visible el botón Cancelar
                
                id_destino = salidaEnEdicion.getIdDestino();
                id_producto = salidaEnEdicion.getIdProducto();
                estado = salidaEnEdicion.getEstado();

                // Cambiar a la pestaña "Agregar Salida"
                if (tab_pane != null && agregar_salida_tab != null) {
                    tab_pane.getSelectionModel().select(agregar_salida_tab);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error al cargar datos para edición: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    // 1. NUEVO MÉTODO: Reset completo del estado después de agregar
    void resetearEstadoDespuesDeAgregar() {
        // 1. Resetear filtro a "Recientes"
        filtroActual = "Recientes";
        cbox_filtrar_por.getSelectionModel().select("Recientes");
        
        // 2. Cargar vista inicial (últimos 20 activos)
        cargarinformaciondetablaSalidaConReajuste(idUsuario);
        
        // 3. Configurar botones para modo "Todos"
        configurarBotonesParaTodos();
        
        // 4. Limpiar selección de tabla
        table_Lista_de_salidas.getSelectionModel().clearSelection();
        
        // 5. Refrescar tabla
        table_Lista_de_salidas.refresh();
        
        System.out.println("Estado reseteado completamente - Filtro: " + filtroActual);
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

    // Verificación previa
    private boolean existeDestino(Connection conn, String descripcion) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Tipo_destino WHERE LOWER(descripcion_destino) = LOWER(?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, descripcion);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    
    @FXML
    private void acc_btn_agregar_tipo(ActionEvent event) {
        
        // 1. Obtener el texto ingresado
        String descripcionDestino = txt_tipo.getText().trim();
        
        // 2. Validar que no esté vacío
        if (descripcionDestino.isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar una descripción para el destino", Alert.AlertType.ERROR);
            return;
        }
        
        
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                // 4. Crear nuevo objeto TipoDestino
                TipoDestino nuevoDestino = new TipoDestino();
                nuevoDestino.setDescripcionDestino(descripcionDestino);
                
                // Verificar duplicado antes de insertar
                if (existeDestino(conn, descripcionDestino)) {
                    mostrarAlerta("Error", "Ya existe un destino con esa descripción", Alert.AlertType.ERROR);
                    return;
                }
                
                // 5. Insertar en la base de datos usando save()
                nuevoDestino.save(conn);
                
                // 6. Si llegamos aquí, la inserción fue exitosa
                // Limpiar el campo de texto
                txt_tipo.clear();
                
                // 7. Recargar el ComboBox de destinos
                cargarComboBoxDestino();
                
                // 8. Mostrar mensaje de éxito
                mostrarAlerta("Éxito", "Destino agregado correctamente", Alert.AlertType.INFORMATION);
                
            } else {
                mostrarAlerta("Error", "No se pudo conectar a la base de datos", Alert.AlertType.ERROR);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error inesperado: " + e.getMessage(), Alert.AlertType.ERROR);
        }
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

        // 1. Validar que todos los campos estén completos
        if (!validarCampos()) {
            return;
        }
        
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                conn.setAutoCommit(false);
                try {
                    if (modoEdicion) {
                        // Actualizar la salida existente
                        Salida salidaActualizada = new Salida();
                        salidaActualizada.setIdSalida(salidaEnEdicion.getIdSalida());
                        salidaActualizada.setIdDestino(id_destino);
                        salidaActualizada.setIdUsuario(idUsuario);
                        salidaActualizada.setFecha(LocalDate.now().toString()); // Usar LocalDate
                        
                        // Guardar cambios
                        salidaActualizada.update(conn);
                        
                        // Actualizar el detalle de salida
                        DetalleSalida detalleActualizado = new DetalleSalida();
                        detalleActualizado.setIdDetalle(salidaEnEdicion.getIdDetalle()); // Usar el ID del detalle original
                        detalleActualizado.setIdSalida(salidaActualizada.getIdSalida());
                        detalleActualizado.setIdProd(id_producto);
                        detalleActualizado.setCant(Integer.parseInt(txt_cantidad.getText().trim()));
                        detalleActualizado.setPrecio(Double.parseDouble(txt_precio.getText().trim()));
                        detalleActualizado.setEstado(estado);
                        
                        // Guardar detalle
                        detalleActualizado.update(conn);
                        
                        conn.commit();
                        mostrarAlerta("Éxito", "Salida actualizada correctamente", Alert.AlertType.INFORMATION);
                        
                    } else {
                        // Código existente para agregar salida
                        Salida nuevaSalida = new Salida();
                        nuevaSalida.setIdDestino(id_destino);
                        nuevaSalida.setIdUsuario(idUsuario);
                        nuevaSalida.setFecha(LocalDate.now().toString()); // Usar LocalDate
                        nuevaSalida.save(conn);

                        DetalleSalida nuevoDetalle = new DetalleSalida();
                        nuevoDetalle.setIdSalida(nuevaSalida.getIdSalida());
                        nuevoDetalle.setIdProd(id_producto);
                        nuevoDetalle.setCant(Integer.parseInt(txt_cantidad.getText().trim()));
                        nuevoDetalle.setPrecio(Double.parseDouble(txt_precio.getText().trim()));
                        nuevoDetalle.setEstado(estado);
                        nuevoDetalle.save(conn);

                        conn.commit();
                        mostrarAlerta("Éxito", "Salida agregada correctamente", Alert.AlertType.INFORMATION);
                    }
                    
                    // Limpiar campos y resetear estado de edición
                    limpiarCampos();
                    modoEdicion = false;
                    salidaEnEdicion = null;
                    btn_agregar_salida.setText("Agregar Salida"); // Volver al texto original
                    btn_cancelar.setVisible(false); // Ocultar botón Cancelar
                    
                    // Recargar la tabla y regresar al filtro inicial
                    resetearEstadoDespuesDeAgregar();
                    
                    // Cambiar a la pestaña "Lista de Salidas"
                    if (tab_pane != null && lista_salidas_tab != null) {
                        tab_pane.getSelectionModel().select(lista_salidas_tab);
                    }

                } catch (Exception e) {
                    conn.rollback();
                    throw e;
                } finally {
                    conn.setAutoCommit(true);
                }
            } else {
                mostrarAlerta("Error", "No se pudo conectar a la base de datos", Alert.AlertType.ERROR);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Por favor, ingrese valores numéricos válidos para cantidad y precio", Alert.AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error de base de datos: " + e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error inesperado: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    @FXML
    private void acc_btn_cancelar(ActionEvent event) {
        // Limpiar campos del formulario
        limpiarCampos();
        
        // Resetear modo edición
        modoEdicion = false;
        salidaEnEdicion = null;
        
        // Restaurar texto del botón "Agregar Salida"
        btn_agregar_salida.setText("Agregar Salida");
        
        // Ocultar el botón "Cancelar"
        btn_cancelar.setVisible(false);
        
        // Cambiar a la pestaña "Lista de Salidas"
        if (tab_pane != null && lista_salidas_tab != null) {
            tab_pane.getSelectionModel().select(lista_salidas_tab);
        }
        mostrarAlerta("Información", "Edición cancelada.", Alert.AlertType.INFORMATION);
    }
    
 //Mejorar el método cambiarAPestanaListaSalidas
    private void cambiarAPestanaListaSalidas() {
        try {
            Node current = btn_agregar_salida;
            while (current != null && !(current instanceof TabPane)) {
                current = current.getParent();
            }
            
            if (current instanceof TabPane) {
                TabPane tabPane = (TabPane) current;
                
                // Buscar la pestaña por múltiples criterios
                for (Tab tab : tabPane.getTabs()) {
                    String tabText = tab.getText();
                    if (tabText != null) {
                        String textoLower = tabText.toLowerCase();
                        if (textoLower.contains("lista") || 
                            textoLower.contains("salidas") || 
                            textoLower.contains("list")) {
                            
                            tabPane.getSelectionModel().select(tab);
                            System.out.println("✅ Cambiando a pestaña: " + tabText);
                            return;
                        }
                    }
                }
                
                // Fallback: primera pestaña
                if (tabPane.getTabs().size() > 0) {
                    tabPane.getSelectionModel().select(0);
                    System.out.println("✅ Cambiando a primera pestaña (fallback)");
                }
            }
        } catch (Exception e) {
            System.err.println("❌ Error al cambiar de pestaña: " + e.getMessage());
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
        // Preseleccionar "Activo" por defecto
        cbox_estado.getSelectionModel().select("Activo");
    
        // También establecer la variable estado con el valor correspondiente
        estado = 1; // 1 para Activo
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
    
    // AGREGAR ESTE MÉTODO
    private void cargarTotalRegistros() {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                totalRegistros = com.Modelo.UsuariosDetallados.getTotalSalidasPorUsuario(conn, idUsuario);
                System.out.println("Total de registros: " + totalRegistros); // Para debug
            }
        } catch (Exception e) {
            e.printStackTrace();
            totalRegistros = 0;
        }
    }
    
    
    // OPCIÓN A: CON REAJUSTE AUTOMÁTICO (numeración siempre consecutiva)
    // Los números se reajustan después de eliminar: 5,4,3,2,1 → eliminar #3 → 4,3,2,1

    private void cargarinformaciondetablaSalidaConReajuste(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                // 1. Obtener los últimos 20 registros
                List<SalidaDetallada> lista = com.Modelo.UsuariosDetallados.get20SalidasPorUsuario(conn, idUsuarioActual);
                
                // 2. Obtener el TOTAL REAL de registros activos
                int totalRegistrosActivos = com.Modelo.UsuariosDetallados.getTotalSalidasPorUsuario(conn, idUsuarioActual);
                
                // 3. ✅ NUMERACIÓN CORRECTA - Usar el total real
                for (int i = 0; i < lista.size(); i++) {
                    SalidaDetallada salida = lista.get(i);
                    // El primer registro (más reciente) lleva el número más alto
                    salida.setNumeroVisual(totalRegistrosActivos - i);
                }
                
                ObservableList<SalidaDetallada> data = FXCollections.observableArrayList(lista);
                table_Lista_de_salidas.setItems(data);
                
                // Debug para verificar
                System.out.println("📊 Total registros activos: " + totalRegistrosActivos);
                System.out.println("📋 Registros mostrados: " + lista.size());
                if (!lista.isEmpty()) {
                    System.out.println("🔢 Numeración: " + lista.get(0).getNumeroVisual() + 
                                    " hasta " + lista.get(lista.size()-1).getNumeroVisual());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    //Metodos de validaciones (Agregar Salida)
    private boolean validarCampos() {
        // Validar destino seleccionado
        if (cbox_destino.getSelectionModel().getSelectedItem() == null) {
            mostrarAlerta("Error", "Debe seleccionar un destino", Alert.AlertType.ERROR);
            return false;
        }
        
        // Validar producto seleccionado
        if (cbox_producto.getSelectionModel().getSelectedItem() == null) {
            mostrarAlerta("Error", "Debe seleccionar un producto", Alert.AlertType.ERROR);
            return false;
        }
        
        // Validar cantidad
        if (txt_cantidad.getText().trim().isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar la cantidad", Alert.AlertType.ERROR);
            return false;
        } try {
            int cantidad = Integer.parseInt(txt_cantidad.getText().trim());
            if (cantidad <= 0) {
                mostrarAlerta("Error", "La cantidad debe ser mayor a 0", Alert.AlertType.ERROR);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "La cantidad debe ser un número válido", Alert.AlertType.ERROR);
            return false;
        }
        
        // Validar precio
        if (txt_precio.getText().trim().isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar el precio", Alert.AlertType.ERROR);
            return false;
        } try {
            double precio = Double.parseDouble(txt_precio.getText().trim());
            if (precio <= 0) {
                mostrarAlerta("Error", "El precio debe ser mayor a 0", Alert.AlertType.ERROR);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El precio debe ser un número válido", Alert.AlertType.ERROR);
            return false;
        }
        
        // Validar estado seleccionado
        if (cbox_estado.getSelectionModel().getSelectedItem() == null) {
            mostrarAlerta("Error", "Debe seleccionar un estado", Alert.AlertType.ERROR);
            return false;
        }
        
        return true;
    }

    //Limpiar los campos después de agregar
    private void limpiarCampos() {
        cbox_destino.getSelectionModel().clearSelection();
        cbox_producto.getSelectionModel().clearSelection();
        txt_cantidad.clear();
        txt_precio.clear();
        cbox_estado.getSelectionModel().clearSelection();
        
        //Resetear variables
        id_destino = 0;
        id_producto = 0;
        estado = 0;
    }

    //Metodo para mostrar alertas
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
