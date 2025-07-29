package com.Dashboard.Controlador;

import com.Database.Servicio_Conexion;
import com.Modelo.Local;
import com.Modelo.LocalDetallado;
import com.Modelo.TipoDePuesto;
import com.Modelo.UsuariosDetallados;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controlador completo para gestión de Tipos de Puesto y Locales
 * @author Carlos Cusme
 */
public class TiposController implements Initializable {

    // Controles de la interfaz - Locales
    @FXML private TableView<LocalDetallado> tabla_locales;
    @FXML private TableColumn<LocalDetallado, Integer> colum_id_local;
    @FXML private TableColumn<LocalDetallado, String> colum_descripcion_local;
    @FXML private TableColumn<LocalDetallado, String> colum_tipo_puesto;
    
    @FXML private TextField txt_filtro_local;
    @FXML private ComboBox<String> combo_filtro_tipo;
    @FXML private ComboBox<String> combo_ordenamiento;
    
    @FXML private TextField txt_descripcion_local;
    @FXML private ComboBox<TipoDePuesto> combo_tipo_puesto;
    @FXML private Button btn_agregar_local;
    @FXML private Button btn_eliminar_local;
    @FXML private Button btn_actualizar_lista;
    
    // Controles de la interfaz - Tipos de Puesto
    @FXML private TableView<TipoDePuesto> tabla_tipos_puesto;
    @FXML private TableColumn<TipoDePuesto, Integer> colum_id_tipo;
    @FXML private TableColumn<TipoDePuesto, String> colum_descripcion_tipo;
    
    @FXML private TextField txt_nuevo_tipo;
    @FXML private Button btn_agregar_tipo;
    @FXML private Button btn_eliminar_tipo;

    // Datos y listas
    private ObservableList<LocalDetallado> listaLocales;
    private ObservableList<TipoDePuesto> listaTiposPuesto;
    private FilteredList<LocalDetallado> localesFiltrados;
    private SortedList<LocalDetallado> localesOrdenados;
    
    private int idUsuarioActual;
    private static final Logger LOGGER = Logger.getLogger(TiposController.class.getName());

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            inicializarComponentes();
            cargarDatosIniciales();
            configurarFiltrosYOrdenamiento();
            configurarEventos();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al inicializar TiposController", e);
            mostrarError("Error de inicialización", "No se pudo inicializar el controlador");
        }
    }

    private void inicializarComponentes() {
        // Configurar columnas de tabla de locales
        if (colum_id_local != null) {
            colum_id_local.setCellValueFactory(new PropertyValueFactory<>("idLocal"));
        }
        if (colum_descripcion_local != null) {
            colum_descripcion_local.setCellValueFactory(new PropertyValueFactory<>("descripcionLocal"));
        }
        if (colum_tipo_puesto != null) {
            colum_tipo_puesto.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        }
        
        // Configurar columnas de tabla de tipos
        if (colum_id_tipo != null) {
            colum_id_tipo.setCellValueFactory(new PropertyValueFactory<>("idPuesto"));
        }
        if (colum_descripcion_tipo != null) {
            colum_descripcion_tipo.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        }
        
        // Inicializar listas
        listaLocales = FXCollections.observableArrayList();
        listaTiposPuesto = FXCollections.observableArrayList();
        
        // Configurar ComboBox de ordenamiento
        if (combo_ordenamiento != null) {
            combo_ordenamiento.setItems(FXCollections.observableArrayList(
                "ID Ascendente", "ID Descendente",
                "Descripción A-Z", "Descripción Z-A",
                "Tipo de Puesto A-Z", "Tipo de Puesto Z-A"
            ));
            combo_ordenamiento.setValue("ID Ascendente");
        }
        
        LOGGER.info("Componentes inicializados correctamente");
    }

    private void cargarDatosIniciales() {
        try {
            // Obtener ID del usuario actual
            if (UsuariosDetallados.getUsuarioSesion() != null) {
                idUsuarioActual = UsuariosDetallados.getUsuarioSesion().getIdUsuario();
            }
            
            // Cargar datos
            cargarLocales();
            cargarTiposPuesto();
            cargarFiltrosTipo();
            
            LOGGER.info("Datos iniciales cargados para usuario: " + idUsuarioActual);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al cargar datos iniciales", e);
            mostrarError("Error de datos", "No se pudieron cargar los datos iniciales");
        }
    }

    private void cargarLocales() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuarioActual);
                listaLocales.clear();
                listaLocales.addAll(locales);
                LOGGER.info("Cargados " + locales.size() + " locales");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al cargar locales", e);
            mostrarError("Error de base de datos", "No se pudieron cargar los locales");
        }
    }

    private void cargarTiposPuesto() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<TipoDePuesto> tipos = TipoDePuesto.getAll(conn);
                listaTiposPuesto.clear();
                listaTiposPuesto.addAll(tipos);
                
                // Actualizar tabla y ComboBox
                if (tabla_tipos_puesto != null) {
                    tabla_tipos_puesto.setItems(listaTiposPuesto);
                }
                if (combo_tipo_puesto != null) {
                    combo_tipo_puesto.setItems(listaTiposPuesto);
                }
                
                LOGGER.info("Cargados " + tipos.size() + " tipos de puesto");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al cargar tipos de puesto", e);
            mostrarError("Error de base de datos", "No se pudieron cargar los tipos de puesto");
        }
    }

    private void cargarFiltrosTipo() {
        if (combo_filtro_tipo == null) return;
        
        List<String> filtros = new ArrayList<>();
        filtros.add("Todos");
        
        for (TipoDePuesto tipo : listaTiposPuesto) {
            filtros.add(tipo.getDescripcion());
        }
        
        combo_filtro_tipo.setItems(FXCollections.observableArrayList(filtros));
        combo_filtro_tipo.setValue("Todos");
    }

    private void configurarFiltrosYOrdenamiento() {
        if (tabla_locales == null) return;
        
        // Crear lista filtrada
        localesFiltrados = new FilteredList<>(listaLocales, p -> true);
        
        // Crear lista ordenada
        localesOrdenados = new SortedList<>(localesFiltrados);
        
        // Vincular a la tabla
        tabla_locales.setItems(localesOrdenados);
        
        // Configurar filtro de texto
        if (txt_filtro_local != null) {
            txt_filtro_local.textProperty().addListener((observable, oldValue, newValue) -> {
                aplicarFiltros();
            });
        }
        
        // Configurar filtro por tipo
        if (combo_filtro_tipo != null) {
            combo_filtro_tipo.valueProperty().addListener((observable, oldValue, newValue) -> {
                aplicarFiltros();
            });
        }
        
        // Configurar ordenamiento
        if (combo_ordenamiento != null) {
            combo_ordenamiento.valueProperty().addListener((observable, oldValue, newValue) -> {
                aplicarOrdenamiento();
            });
        }
    }

    private void aplicarFiltros() {
        if (localesFiltrados == null) return;
        
        localesFiltrados.setPredicate(local -> {
            // Filtro por texto
            if (txt_filtro_local != null) {
                String filtroTexto = txt_filtro_local.getText();
                if (filtroTexto != null && !filtroTexto.isEmpty()) {
                    String textoLower = filtroTexto.toLowerCase();
                    if (!local.getDescripcionLocal().toLowerCase().contains(textoLower) &&
                        !String.valueOf(local.getIdLocal()).contains(textoLower)) {
                        return false;
                    }
                }
            }
            
            // Filtro por tipo
            if (combo_filtro_tipo != null) {
                String filtroTipo = combo_filtro_tipo.getValue();
                if (filtroTipo != null && !"Todos".equals(filtroTipo)) {
                    if (!local.getPuesto().equals(filtroTipo)) {
                        return false;
                    }
                }
            }
            
            return true;
        });
    }

    private void aplicarOrdenamiento() {
        if (combo_ordenamiento == null || localesOrdenados == null) return;
        
        String ordenamiento = combo_ordenamiento.getValue();
        Comparator<LocalDetallado> comparator = null;
        
        switch (ordenamiento) {
            case "ID Ascendente":
                comparator = Comparator.comparing(LocalDetallado::getIdLocal);
                break;
            case "ID Descendente":
                comparator = Comparator.comparing(LocalDetallado::getIdLocal).reversed();
                break;
            case "Descripción A-Z":
                comparator = Comparator.comparing(LocalDetallado::getDescripcionLocal);
                break;
            case "Descripción Z-A":
                comparator = Comparator.comparing(LocalDetallado::getDescripcionLocal).reversed();
                break;
            case "Tipo de Puesto A-Z":
                comparator = Comparator.comparing(LocalDetallado::getPuesto);
                break;
            case "Tipo de Puesto Z-A":
                comparator = Comparator.comparing(LocalDetallado::getPuesto).reversed();
                break;
        }
        
        if (comparator != null) {
            localesOrdenados.setComparator(comparator);
        }
    }

    private void configurarEventos() {
        // Configurar selección en tabla de tipos para habilitar eliminación
        if (tabla_tipos_puesto != null && btn_eliminar_tipo != null) {
            tabla_tipos_puesto.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
                btn_eliminar_tipo.setDisable(newSelection == null);
            });
        }
        
        // Configurar selección en tabla de locales para habilitar eliminación
        if (tabla_locales != null && btn_eliminar_local != null) {
            tabla_locales.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
                btn_eliminar_local.setDisable(newSelection == null);
            });
        }
    }

    // === EVENTOS DE BOTONES ===

    @FXML
    private void agregarTipoPuesto(ActionEvent event) {
        if (txt_nuevo_tipo == null) return;
        
        String descripcion = txt_nuevo_tipo.getText().trim();
        
        if (descripcion.isEmpty()) {
            mostrarAdvertencia("Campo requerido", "Debe ingresar una descripción para el tipo de puesto");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                TipoDePuesto nuevoTipo = new TipoDePuesto();
                nuevoTipo.setDescripcion(descripcion);
                nuevoTipo.save(conn);
                
                // Recargar datos
                cargarTiposPuesto();
                cargarFiltrosTipo();
                
                // Limpiar campo
                txt_nuevo_tipo.clear();
                
                mostrarInformacion("Éxito", "Tipo de puesto agregado correctamente");
                LOGGER.info("Nuevo tipo de puesto creado: " + descripcion);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al agregar tipo de puesto", e);
            mostrarError("Error de base de datos", "No se pudo agregar el tipo de puesto");
        }
    }

    @FXML
    private void agregarLocal(ActionEvent event) {
        if (txt_descripcion_local == null || combo_tipo_puesto == null) return;
        
        String descripcion = txt_descripcion_local.getText().trim();
        TipoDePuesto tipoSeleccionado = combo_tipo_puesto.getValue();
        
        if (descripcion.isEmpty()) {
            mostrarAdvertencia("Campo requerido", "Debe ingresar una descripción para el local");
            return;
        }
        
        if (tipoSeleccionado == null) {
            mostrarAdvertencia("Campo requerido", "Debe seleccionar un tipo de puesto");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                Local nuevoLocal = new Local();
                nuevoLocal.setIdUsuario(idUsuarioActual);
                nuevoLocal.setDescripcionLocal(descripcion);
                nuevoLocal.setIdPuesto(tipoSeleccionado.getIdPuesto());
                nuevoLocal.save(conn);
                
                // Recargar locales
                cargarLocales();
                
                // Limpiar campos
                txt_descripcion_local.clear();
                combo_tipo_puesto.setValue(null);
                
                mostrarInformacion("Éxito", "Local agregado correctamente");
                LOGGER.info("Nuevo local creado: " + descripcion);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al agregar local", e);
            mostrarError("Error de base de datos", "No se pudo agregar el local");
        }
    }

    @FXML
    private void eliminarTipoPuesto(ActionEvent event) {
        if (tabla_tipos_puesto == null) return;
        
        TipoDePuesto tipoSeleccionado = tabla_tipos_puesto.getSelectionModel().getSelectedItem();
        
        if (tipoSeleccionado == null) {
            mostrarAdvertencia("Selección requerida", "Debe seleccionar un tipo de puesto para eliminar");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                tipoSeleccionado.delete(conn);
                
                // Recargar datos
                cargarTiposPuesto();
                cargarFiltrosTipo();
                cargarLocales(); // Recargar para actualizar referencias
                
                mostrarInformacion("Éxito", "Tipo de puesto eliminado correctamente");
                LOGGER.info("Tipo de puesto eliminado: " + tipoSeleccionado.getDescripcion());
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar tipo de puesto", e);
            mostrarError("Error de base de datos", "No se pudo eliminar el tipo de puesto");
        }
    }

    @FXML
    private void eliminarLocal(ActionEvent event) {
        if (tabla_locales == null) return;
        
        LocalDetallado localSeleccionado = tabla_locales.getSelectionModel().getSelectedItem();
        
        if (localSeleccionado == null) {
            mostrarAdvertencia("Selección requerida", "Debe seleccionar un local para eliminar");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                Local local = Local.getById(conn, localSeleccionado.getIdLocal());
                if (local != null) {
                    local.delete(conn);
                    
                    // Recargar locales
                    cargarLocales();
                    
                    mostrarInformacion("Éxito", "Local eliminado correctamente");
                    LOGGER.info("Local eliminado: " + localSeleccionado.getDescripcionLocal());
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar local", e);
            mostrarError("Error de base de datos", "No se pudo eliminar el local");
        }
    }

    @FXML
    private void actualizarLista(ActionEvent event) {
        cargarLocales();
        cargarTiposPuesto();
        cargarFiltrosTipo();
        mostrarInformacion("Actualizado", "Las listas han sido actualizadas");
    }

    // === MÉTODOS PÚBLICOS ===

    public ObservableList<LocalDetallado> getLocalesFiltrados() {
        return localesOrdenados != null ? localesOrdenados : listaLocales;
    }

    public ObservableList<TipoDePuesto> getTiposPuesto() {
        return listaTiposPuesto;
    }

    public LocalDetallado getLocalPorId(int idLocal) {
        return listaLocales.stream()
                .filter(local -> local.getIdLocal() == idLocal)
                .findFirst()
                .orElse(null);
    }

    public TipoDePuesto getTipoPorId(int idTipo) {
        return listaTiposPuesto.stream()
                .filter(tipo -> tipo.getIdPuesto() == idTipo)
                .findFirst()
                .orElse(null);
    }

    // === MÉTODOS DE UTILIDAD ===

    private void mostrarError(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarAdvertencia(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void mostrarInformacion(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}