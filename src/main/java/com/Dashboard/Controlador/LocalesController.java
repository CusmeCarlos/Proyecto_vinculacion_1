package com.Dashboard.Controlador;

import com.Database.Servicio_Conexion;
import com.Modelo.Local;
import com.Modelo.LocalDetallado;
import com.Modelo.TipoDePuesto;
import com.Modelo.UsuariosDetallados;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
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
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * Controlador mejorado para la gestión de Locales
 * Compatible con el FXML existente del proyecto
 * @author Carlos Cusme
 */
public class LocalesController implements Initializable {

    // === CONTROLES DE LA INTERFAZ EXISTENTE ===
    @FXML private TabPane tab_pane;
    @FXML private Tab tab0;
    @FXML private Tab tab1;
    
    // Controles originales (sin tipos genéricos para evitar warnings)
    @SuppressWarnings("rawtypes")
    @FXML private ComboBox filtrar_local;
    @FXML private Button btn_eliminar;
    @FXML private Button btn_editar;
    @FXML private TextField tipo_puesto;
    @FXML private Button btn_Agg_tipo;
    @SuppressWarnings("rawtypes")
    @FXML private ComboBox selec_categoria;
    @FXML private TextField descripcion;
    @FXML private Button btn_agg_salida;
    @SuppressWarnings("rawtypes")
    @FXML private TableView tabla_locales;
    @SuppressWarnings("rawtypes")
    @FXML private TableColumn colum_tipo_puesto;
    @SuppressWarnings("rawtypes")
    @FXML private TableColumn colum_descripcion_local;
    
    // Controles adicionales modernos (si están disponibles)
    @FXML private TableView<LocalDetallado> tabla_locales_detallada;
    @FXML private TableColumn<LocalDetallado, Integer> colum_id_local;
    @FXML private TableColumn<LocalDetallado, String> colum_descripcion_local_det;
    @FXML private TableColumn<LocalDetallado, String> colum_tipo_puesto_det;
    
    @FXML private TextField txt_filtro_local;
    @FXML private ComboBox<String> combo_filtro_tipo;
    @FXML private ComboBox<String> combo_ordenamiento;
    @FXML private Button btn_actualizar_lista;
    @FXML private Button btn_eliminar_local;
    
    @FXML private TextField txt_descripcion_local;
    @FXML private ComboBox<TipoDePuesto> combo_tipo_puesto;
    @FXML private Button btn_agregar_local;
    
    @FXML private TableView<TipoDePuesto> tabla_tipos_puesto;
    @FXML private TableColumn<TipoDePuesto, Integer> colum_id_tipo;
    @FXML private TableColumn<TipoDePuesto, String> colum_descripcion_tipo;
    
    @FXML private TextField txt_nuevo_tipo;
    @FXML private Button btn_agregar_tipo;
    @FXML private Button btn_eliminar_tipo;
    
    @FXML private Label lbl_total_locales;
    @FXML private Label lbl_total_tipos;
    @FXML private Label lbl_tipo_mas_usado;
    @FXML private Label lbl_info_usuario;
    @FXML private Label lbl_info_actualizacion;

    // === DATOS Y LISTAS ===
    private ObservableList<LocalDetallado> listaLocales;
    private ObservableList<TipoDePuesto> listaTiposPuesto;
    private FilteredList<LocalDetallado> localesFiltrados;
    private SortedList<LocalDetallado> localesOrdenados;
    
    private int idUsuarioActual;
    private static final Logger LOGGER = Logger.getLogger(LocalesController.class.getName());

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            inicializarComponentes();
            cargarDatosIniciales();
            configurarFiltrosYOrdenamiento();
            configurarEventos();
            actualizarEstadisticas();
            
            LOGGER.info("LocalesController inicializado correctamente");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al inicializar LocalesController", e);
            mostrarError("Error de Inicialización", "No se pudo inicializar el controlador");
        }
    }

    @SuppressWarnings("unchecked")
    private void inicializarComponentes() {
        // Configurar columnas de tablas
        if (colum_id_local != null) {
            colum_id_local.setCellValueFactory(new PropertyValueFactory<>("idLocal"));
        }
        if (colum_descripcion_local_det != null) {
            colum_descripcion_local_det.setCellValueFactory(new PropertyValueFactory<>("descripcionLocal"));
        }
        if (colum_tipo_puesto_det != null) {
            colum_tipo_puesto_det.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        }
        if (colum_descripcion_local != null) {
            colum_descripcion_local.setCellValueFactory(new PropertyValueFactory<>("descripcionLocal"));
        }
        if (colum_tipo_puesto != null) {
            colum_tipo_puesto.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        }
        if (colum_id_tipo != null) {
            colum_id_tipo.setCellValueFactory(new PropertyValueFactory<>("idPuesto"));
        }
        if (colum_descripcion_tipo != null) {
            colum_descripcion_tipo.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        }
        
        // Inicializar listas
        listaLocales = FXCollections.observableArrayList();
        listaTiposPuesto = FXCollections.observableArrayList();
        
        // Configurar opciones de ordenamiento
        if (combo_ordenamiento != null) {
            combo_ordenamiento.setItems(FXCollections.observableArrayList(
                "ID Ascendente", "ID Descendente",
                "Descripción A-Z", "Descripción Z-A", 
                "Tipo de Puesto A-Z", "Tipo de Puesto Z-A"
            ));
            combo_ordenamiento.setValue("ID Ascendente");
        }
        
        LOGGER.info("Componentes inicializados");
    }

    private void cargarDatosIniciales() {
        try {
            if (UsuariosDetallados.getUsuarioSesion() != null) {
                idUsuarioActual = UsuariosDetallados.getUsuarioSesion().getIdUsuario();
                
                if (lbl_info_usuario != null) {
                    lbl_info_usuario.setText("Usuario actual: " + 
                        UsuariosDetallados.getUsuarioSesion().getNombres());
                }
            }
            
            cargarLocales();
            cargarTiposPuesto();
            cargarFiltrosTipo();
            
            if (lbl_info_actualizacion != null) {
                lbl_info_actualizacion.setText("Última actualización: " + 
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
            }
            
            LOGGER.info("Datos iniciales cargados para usuario: " + idUsuarioActual);
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al cargar datos iniciales", e);
            mostrarError("Error de Datos", "No se pudieron cargar los datos iniciales");
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarLocales() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuarioActual);
                listaLocales.clear();
                listaLocales.addAll(locales);
                
                if (tabla_locales_detallada != null) {
                    tabla_locales_detallada.setItems(listaLocales);
                }
                if (tabla_locales != null) {
                    tabla_locales.setItems(listaLocales);
                }
                
                LOGGER.info("Cargados " + locales.size() + " locales");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al cargar locales", e);
            mostrarError("Error de Base de Datos", "No se pudieron cargar los locales");
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarTiposPuesto() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<TipoDePuesto> tipos = TipoDePuesto.getAll(conn);
                listaTiposPuesto.clear();
                listaTiposPuesto.addAll(tipos);
                
                if (tabla_tipos_puesto != null) {
                    tabla_tipos_puesto.setItems(listaTiposPuesto);
                }
                if (combo_tipo_puesto != null) {
                    combo_tipo_puesto.setItems(listaTiposPuesto);
                }
                if (selec_categoria != null) {
                    selec_categoria.setItems(listaTiposPuesto);
                }
                
                LOGGER.info("Cargados " + tipos.size() + " tipos de puesto");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al cargar tipos de puesto", e);
            mostrarError("Error de Base de Datos", "No se pudieron cargar los tipos de puesto");
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarFiltrosTipo() {
        ObservableList<String> filtros = FXCollections.observableArrayList();
        filtros.add("Todos");
        
        for (TipoDePuesto tipo : listaTiposPuesto) {
            filtros.add(tipo.getDescripcion());
        }
        
        if (combo_filtro_tipo != null) {
            combo_filtro_tipo.setItems(filtros);
            combo_filtro_tipo.setValue("Todos");
        }
        
        if (filtrar_local != null) {
            filtrar_local.setItems(filtros);
            filtrar_local.setValue("Todos");
        }
    }

    @SuppressWarnings("unchecked")
    private void configurarFiltrosYOrdenamiento() {
        if (listaLocales == null) return;
        
        // Crear lista filtrada
        localesFiltrados = new FilteredList<>(listaLocales, p -> true);
        
        // Crear lista ordenada
        localesOrdenados = new SortedList<>(localesFiltrados);
        
        // Vincular a las tablas disponibles
        if (tabla_locales_detallada != null) {
            tabla_locales_detallada.setItems(localesOrdenados);
        }
        if (tabla_locales != null) {
            tabla_locales.setItems(localesOrdenados);
        }
        
        // Configurar listeners para filtros
        if (txt_filtro_local != null) {
            txt_filtro_local.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        }
        
        if (combo_filtro_tipo != null) {
            combo_filtro_tipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        }
        
        if (filtrar_local != null) {
            filtrar_local.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        }
        
        if (combo_ordenamiento != null) {
            combo_ordenamiento.valueProperty().addListener((obs, oldVal, newVal) -> aplicarOrdenamiento());
        }
    }

    private void aplicarFiltros() {
        if (localesFiltrados == null) return;
        
        localesFiltrados.setPredicate(local -> {
            // Filtro por texto
            String filtroTexto = null;
            if (txt_filtro_local != null) {
                filtroTexto = txt_filtro_local.getText();
            }
            
            if (filtroTexto != null && !filtroTexto.trim().isEmpty()) {
                String texto = filtroTexto.toLowerCase().trim();
                if (!local.getDescripcionLocal().toLowerCase().contains(texto) &&
                    !String.valueOf(local.getIdLocal()).contains(texto)) {
                    return false;
                }
            }
            
            // Filtro por tipo
            String filtroTipo = null;
            if (combo_filtro_tipo != null) {
                filtroTipo = combo_filtro_tipo.getValue();
            } else if (filtrar_local != null) {
                Object valor = filtrar_local.getValue();
                filtroTipo = valor != null ? valor.toString() : null;
            }
            
            if (filtroTipo != null && !"Todos".equals(filtroTipo)) {
                if (!local.getPuesto().equals(filtroTipo)) {
                    return false;
                }
            }
            
            return true;
        });
        
        actualizarEstadisticas();
    }

    private void aplicarOrdenamiento() {
        if (combo_ordenamiento == null || localesOrdenados == null) return;
        
        String ordenamiento = combo_ordenamiento.getValue();
        if (ordenamiento == null) return;
        
        switch (ordenamiento) {
            case "ID Ascendente":
                localesOrdenados.setComparator((a, b) -> Integer.compare(a.getIdLocal(), b.getIdLocal()));
                break;
            case "ID Descendente":
                localesOrdenados.setComparator((a, b) -> Integer.compare(b.getIdLocal(), a.getIdLocal()));
                break;
            case "Descripción A-Z":
                localesOrdenados.setComparator((a, b) -> a.getDescripcionLocal().compareToIgnoreCase(b.getDescripcionLocal()));
                break;
            case "Descripción Z-A":
                localesOrdenados.setComparator((a, b) -> b.getDescripcionLocal().compareToIgnoreCase(a.getDescripcionLocal()));
                break;
            case "Tipo de Puesto A-Z":
                localesOrdenados.setComparator((a, b) -> a.getPuesto().compareToIgnoreCase(b.getPuesto()));
                break;
            case "Tipo de Puesto Z-A":
                localesOrdenados.setComparator((a, b) -> b.getPuesto().compareToIgnoreCase(a.getPuesto()));
                break;
        }
    }

    private void configurarEventos() {
        if (tabla_tipos_puesto != null && btn_eliminar_tipo != null) {
            tabla_tipos_puesto.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
                btn_eliminar_tipo.setDisable(selected == null);
            });
        }
        
        if (tabla_locales_detallada != null && btn_eliminar_local != null) {
            tabla_locales_detallada.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
                btn_eliminar_local.setDisable(selected == null);
            });
        }
        
        if (tabla_locales != null && btn_eliminar != null) {
            tabla_locales.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
                btn_eliminar.setDisable(selected == null);
            });
        }
    }

    private void actualizarEstadisticas() {
        try {
            if (lbl_total_locales != null) {
                lbl_total_locales.setText(String.valueOf(listaLocales.size()));
            }
            
            if (lbl_total_tipos != null) {
                lbl_total_tipos.setText(String.valueOf(listaTiposPuesto.size()));
            }
            
            if (lbl_tipo_mas_usado != null) {
                String tipoMasUsado = calcularTipoMasUsado();
                lbl_tipo_mas_usado.setText(tipoMasUsado);
            }
            
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error al actualizar estadísticas", e);
        }
    }

    private String calcularTipoMasUsado() {
        if (listaLocales.isEmpty()) return "N/A";
        
        Map<String, Long> conteoTipos = listaLocales.stream()
            .collect(Collectors.groupingBy(LocalDetallado::getPuesto, Collectors.counting()));
        
        return conteoTipos.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("N/A");
    }

    // === EVENTOS DE BOTONES ===

    @FXML
    private void agregarTipoPuesto(ActionEvent event) {
        TextField campoTexto = txt_nuevo_tipo != null ? txt_nuevo_tipo : tipo_puesto;
        
        if (campoTexto == null) return;
        
        String descripcion = campoTexto.getText().trim();
        
        if (descripcion.isEmpty()) {
            mostrarAdvertencia("Campo Requerido", "Debe ingresar una descripción para el tipo de puesto");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                TipoDePuesto nuevoTipo = new TipoDePuesto();
                nuevoTipo.setDescripcion(descripcion);
                nuevoTipo.save(conn);
                
                cargarTiposPuesto();
                cargarFiltrosTipo();
                
                campoTexto.clear();
                
                mostrarInformacion("Éxito", "Tipo de puesto agregado correctamente");
                LOGGER.info("Nuevo tipo de puesto creado: " + descripcion);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al agregar tipo de puesto", e);
            mostrarError("Error de Base de Datos", "No se pudo agregar el tipo de puesto");
        }
    }

    @FXML
    private void agregarLocal(ActionEvent event) {
        TextField campoDescripcion = txt_descripcion_local != null ? txt_descripcion_local : descripcion;
        @SuppressWarnings("rawtypes")
        ComboBox campoTipo = combo_tipo_puesto != null ? combo_tipo_puesto : selec_categoria;
        
        if (campoDescripcion == null || campoTipo == null) return;
        
        String descripcionLocal = campoDescripcion.getText().trim();
        Object tipoSeleccionado = campoTipo.getValue();
        
        if (descripcionLocal.isEmpty()) {
            mostrarAdvertencia("Campo Requerido", "Debe ingresar una descripción para el local");
            return;
        }
        
        if (tipoSeleccionado == null) {
            mostrarAdvertencia("Campo Requerido", "Debe seleccionar un tipo de puesto");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                Local nuevoLocal = new Local();
                nuevoLocal.setIdUsuario(idUsuarioActual);
                nuevoLocal.setDescripcionLocal(descripcionLocal);
                
                int idTipo;
                if (tipoSeleccionado instanceof TipoDePuesto) {
                    idTipo = ((TipoDePuesto) tipoSeleccionado).getIdPuesto();
                } else {
                    String descTipo = tipoSeleccionado.toString();
                    TipoDePuesto tipo = listaTiposPuesto.stream()
                        .filter(t -> t.getDescripcion().equals(descTipo))
                        .findFirst()
                        .orElse(null);
                    
                    if (tipo == null) {
                        mostrarAdvertencia("Error", "Tipo de puesto no válido");
                        return;
                    }
                    idTipo = tipo.getIdPuesto();
                }
                
                nuevoLocal.setIdPuesto(idTipo);
                nuevoLocal.save(conn);
                
                cargarLocales();
                actualizarEstadisticas();
                
                campoDescripcion.clear();
                campoTipo.setValue(null);
                
                mostrarInformacion("Éxito", "Local agregado correctamente");
                LOGGER.info("Nuevo local creado: " + descripcionLocal);
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al agregar local", e);
            mostrarError("Error de Base de Datos", "No se pudo agregar el local");
        }
    }

    @FXML
    private void eliminarLocal(ActionEvent event) {
        LocalDetallado localSeleccionado = null;
        
        if (tabla_locales_detallada != null) {
            localSeleccionado = tabla_locales_detallada.getSelectionModel().getSelectedItem();
        } else if (tabla_locales != null) {
            Object selected = tabla_locales.getSelectionModel().getSelectedItem();
            if (selected instanceof LocalDetallado) {
                localSeleccionado = (LocalDetallado) selected;
            }
        }
        
        if (localSeleccionado == null) {
            mostrarAdvertencia("Selección Requerida", "Debe seleccionar un local para eliminar");
            return;
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                Local local = Local.getById(conn, localSeleccionado.getIdLocal());
                if (local != null) {
                    local.delete(conn);
                    
                    cargarLocales();
                    actualizarEstadisticas();
                    
                    mostrarInformacion("Éxito", "Local eliminado correctamente");
                    LOGGER.info("Local eliminado: " + localSeleccionado.getDescripcionLocal());
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar local", e);
            mostrarError("Error de Base de Datos", "No se pudo eliminar el local");
        }
    }

    @FXML
    private void actualizarLista(ActionEvent event) {
        cargarLocales();
        cargarTiposPuesto();
        cargarFiltrosTipo();
        actualizarEstadisticas();
        
        if (lbl_info_actualizacion != null) {
            lbl_info_actualizacion.setText("Última actualización: " + 
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        }
        
        mostrarInformacion("Actualizado", "Las listas han sido actualizadas correctamente");
    }

    // === EVENTOS ORIGINALES (compatibilidad) ===

    @FXML
    private void eliminarcategoria(ActionEvent event) {
        eliminarLocal(event);
    }

    @FXML
    private void editarcategoria(ActionEvent event) {
        mostrarInformacion("Función en Desarrollo", "La función de editar estará disponible pronto");
    }

    // === MÉTODOS PÚBLICOS ===

    public ObservableList<LocalDetallado> getLocalesFiltrados() {
        return localesOrdenados != null ? localesOrdenados : listaLocales;
    }

    public ObservableList<TipoDePuesto> getTiposPuesto() {
        return listaTiposPuesto;
    }

    public LocalDetallado buscarLocalPorId(int idLocal) {
        return listaLocales.stream()
                .filter(local -> local.getIdLocal() == idLocal)
                .findFirst()
                .orElse(null);
    }

    public List<LocalDetallado> getLocalesPorTipo(String tipoPuesto) {
        return listaLocales.stream()
                .filter(local -> local.getPuesto().equals(tipoPuesto))
                .collect(Collectors.toList());
    }

    public void recargarDatos() {
        actualizarLista(null);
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