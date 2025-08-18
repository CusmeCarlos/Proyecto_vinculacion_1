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
import java.util.ArrayList;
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
import javafx.scene.control.ListCell;
import javafx.util.StringConverter;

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
    private ComboBox selec_categoria;
    @FXML private TextField descripcion;
    @FXML private Button btn_agg_salida;
    @SuppressWarnings("rawtypes")
    @FXML private TableView tabla_locales;
    @SuppressWarnings("rawtypes")
    @FXML private TableColumn colum_tipo_puesto;
    @SuppressWarnings("rawtypes")
    @FXML private TableColumn colum_descripcion_local;
    // === AGREGAR NUEVA COLUMNA ===
    @SuppressWarnings("rawtypes")
    @FXML private TableColumn colum_num_visual; // NUEVA COLUMNA para numeración
    
    // Controles adicionales modernos (si están disponibles)
    private TableView<LocalDetallado> tabla_locales_detallada;
    private TableColumn<LocalDetallado, Integer> colum_id_local;
    private TableColumn<LocalDetallado, String> colum_descripcion_local_det;
    private TableColumn<LocalDetallado, String> colum_tipo_puesto_det;
    
    private TextField txt_filtro_local;
    private ComboBox<String> combo_filtro_tipo;
    private ComboBox<String> combo_ordenamiento;
    private Button btn_eliminar_local;
    
    private TextField txt_descripcion_local;
    @FXML
    private ComboBox<TipoDePuesto> combo_tipo_puesto;
    
    private TableView<TipoDePuesto> tabla_tipos_puesto;
    private TableColumn<TipoDePuesto, Integer> colum_id_tipo;
    private TableColumn<TipoDePuesto, String> colum_descripcion_tipo;
    
    private TextField txt_nuevo_tipo;
    private Button btn_eliminar_tipo;
    
    private Label lbl_total_locales;
    private Label lbl_total_tipos;
    private Label lbl_tipo_mas_usado;
    private Label lbl_info_usuario;
    private Label lbl_info_actualizacion;

    // === DATOS Y LISTAS ===
    private ObservableList<LocalDetallado> listaLocales;
    private ObservableList<TipoDePuesto> listaTiposPuesto;
    private FilteredList<LocalDetallado> localesFiltrados;
    private SortedList<LocalDetallado> localesOrdenados;
    
    private int idUsuarioActual;
    private static final Logger LOGGER = Logger.getLogger(LocalesController.class.getName());
    
    // === AGREGAR VARIABLE DE CONTROL ===
    private int totalRegistrosLocales = 0; // Variable para controlar total de registros
    @FXML
    private Button btn_cancelar;
    
    // === VARIABLES PARA EDICIÓN ===
    private LocalDetallado localEnEdicion = null;
    private boolean modoEdicion = false;
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        // AGREGAR CONFIGURACIÓN DE LA NUEVA COLUMNA
        if (colum_num_visual != null) {
            colum_num_visual.setCellValueFactory(new PropertyValueFactory<>("numeroVisual"));
        }
        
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
    
    // === AGREGAR MÉTODO PARA CARGAR TOTAL DE REGISTROS ===
    private void cargarTotalRegistrosLocales() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                // Necesitarás crear este método en tu clase UsuariosDetallados
                totalRegistrosLocales = UsuariosDetallados.getTotalLocalesPorUsuario(conn, idUsuarioActual);
                System.out.println("Total de registros locales: " + totalRegistrosLocales); // Para debug
            }
        } catch (Exception e) {
            e.printStackTrace();
            totalRegistrosLocales = 0;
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
        // Configurar el botón de agregar/actualizar
        if (btn_agg_salida != null) { // Asumiendo que btn_agg_salida es el botón de "Agregar Local"
            btn_agg_salida.setText("Agregar Local");
        }
        // Si tienes un botón de cancelar edición, inicialízalo oculto
        //@FXML private Button btn_cancelar; // Asegúrate de tenerlo en tu FXML
        if (btn_cancelar != null) {
        btn_cancelar.setVisible(false);
        btn_cancelar.setOnAction(this::cancelarEdicion);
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
            // 1. Cargar total de registros primero
            cargarTotalRegistrosLocales();
            
            // 2. Obtener los locales
            List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuarioActual);
            
            // 3. NUMERACIÓN INICIAL CORRECTA (más reciente primero con número más alto)
            for (int i = 0; i < locales.size(); i++) {
                LocalDetallado local = locales.get(i);
                // El primer registro (más reciente) lleva el número más alto
                local.setNumeroVisual(totalRegistrosLocales - i);
            }
            
            listaLocales.clear();
            listaLocales.addAll(locales);
            
            // Debug para verificar carga
            System.out.println("📊 Total registros locales: " + totalRegistrosLocales);
            System.out.println("📋 Registros cargados: " + locales.size());
            if (!locales.isEmpty()) {
                System.out.println("🔢 Numeración inicial: " + locales.get(0).getNumeroVisual() + 
                                 " hasta " + locales.get(locales.size()-1).getNumeroVisual());
            }
            
            LOGGER.info("Cargados " + locales.size() + " locales");
        }
    } catch (SQLException e) {
        LOGGER.log(Level.SEVERE, "Error al cargar locales", e);
        mostrarError("Error de Base de Datos", "No se pudieron cargar los locales");
    }
}

// MÉTODO NUEVO: Renumerar visualmente los elementos filtrados
private void renumerarElementosFiltrados() {
    if (localesFiltrados == null || localesOrdenados == null) return;
    
    // Obtener la lista actual de elementos visibles (filtrados y ordenados)
    List<LocalDetallado> elementosVisibles = new ArrayList<>();
    for (LocalDetallado local : localesOrdenados) {
        elementosVisibles.add(local);
    }
    
    // CORRECCIÓN: Renumerar con el número MÁS ALTO primero (más reciente primero)
    int totalVisibles = elementosVisibles.size();
    for (int i = 0; i < elementosVisibles.size(); i++) {
        LocalDetallado local = elementosVisibles.get(i);
        // El primer elemento (índice 0) lleva el número más alto
        // El último elemento lleva el número 1
        local.setNumeroVisual(totalVisibles - i);
    }
    
    // Forzar actualización de la tabla
    if (tabla_locales != null) {
        tabla_locales.refresh();
    }
    if (tabla_locales_detallada != null) {
        tabla_locales_detallada.refresh();
    }
    
    // Debug para verificar renumeración
    System.out.println("🔄 Renumeración completada: " + elementosVisibles.size() + " elementos");
    if (!elementosVisibles.isEmpty()) {
        System.out.println("📊 Nueva numeración: " + totalVisibles + " hasta 1 (más reciente primero)");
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
    // Para combo_filtro_tipo (si existe)
    if (combo_filtro_tipo != null) {
        ObservableList<String> filtros = FXCollections.observableArrayList();
        filtros.add("Todos");
        
        for (TipoDePuesto tipo : listaTiposPuesto) {
            filtros.add(tipo.getDescripcion());
        }
        
        combo_filtro_tipo.setItems(filtros);
        combo_filtro_tipo.setValue("Todos");
    }
    
    // Para filtrar_local (ComboBox original del FXML)
    if (filtrar_local != null) {
        ObservableList<Object> filtros = FXCollections.observableArrayList();
        filtros.add("Todos"); // Agregar opción "Todos" como String
        
        // Agregar los objetos TipoDePuesto directamente
        for (TipoDePuesto tipo : listaTiposPuesto) {
            filtros.add(tipo);
        }
        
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
    
    // CORRECCIÓN CRÍTICA: Asignar la lista ordenada a las tablas
    if (tabla_locales_detallada != null) {
        tabla_locales_detallada.setItems(localesOrdenados);
    }
    if (tabla_locales != null) {
        tabla_locales.setItems(localesOrdenados);
    }
    
    // Configurar el ComboBox de filtro
    configurarComboBoxFiltro();
    
    // Configurar listeners para filtros
    if (txt_filtro_local != null) {
        txt_filtro_local.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
    }
    
    if (combo_filtro_tipo != null) {
        combo_filtro_tipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
    }
    
    if (filtrar_local != null) {
        filtrar_local.valueProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("🔍 Filtro seleccionado: " + newVal); // Para debug
            aplicarFiltros();
        });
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
        
        // FILTRO POR TIPO DE PUESTO
        String filtroTipo = null;
        if (combo_filtro_tipo != null) {
            filtroTipo = combo_filtro_tipo.getValue();
        } else if (filtrar_local != null) {
            Object valor = filtrar_local.getValue();
            
            // Debug para ver qué valor se está seleccionando
            System.out.println("🔍 Valor del filtro: " + valor + " (Tipo: " + (valor != null ? valor.getClass().getSimpleName() : "null") + ")");
            
            if (valor instanceof TipoDePuesto) {
                filtroTipo = ((TipoDePuesto) valor).getDescripcion();
                System.out.println("📝 Descripción obtenida: " + filtroTipo);
            } else if (valor instanceof String) {
                filtroTipo = (String) valor;
            } else if (valor != null) {
                filtroTipo = valor.toString();
            }
        }
        
        if (filtroTipo != null && !"Todos".equals(filtroTipo)) {
            // Debug para comparación
            System.out.println("🔍 Comparando: '" + local.getPuesto() + "' con filtro '" + filtroTipo + "'");
            
            if (!local.getPuesto().equals(filtroTipo)) {
                return false;
            }
        }
        
        return true;
    });
    
    // Debug para mostrar resultados
    System.out.println("📊 Locales filtrados: " + localesFiltrados.size() + " de " + listaLocales.size());
    
    // ✨ NUEVA LÍNEA: Renumerar elementos después de filtrar
    renumerarElementosFiltrados();
    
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
    
    // ✨ NUEVA LÍNEA: Renumerar elementos después de ordenar
    renumerarElementosFiltrados();
}

    private void configurarEventos() {
        if (tabla_tipos_puesto != null && btn_eliminar_tipo != null) {
            tabla_tipos_puesto.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
                btn_eliminar_tipo.setDisable(selected == null);
            });
        }

        // Si tienes tabla_locales_detallada, usa esa. Si no, usa tabla_locales.
        TableView<LocalDetallado> tablaPrincipalLocales = (tabla_locales_detallada != null) ? tabla_locales_detallada : tabla_locales;

        if (tablaPrincipalLocales != null) {
            tablaPrincipalLocales.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
                // Habilitar/deshabilitar botones de eliminar y editar de la tabla
                if (btn_eliminar_local != null) {
                    btn_eliminar_local.setDisable(selected == null);
                }
                if (btn_eliminar != null) { // El btn_eliminar original del FXML
                    btn_eliminar.setDisable(selected == null);
                }
                if (btn_editar != null) { // El btn_editar original del FXML
                    btn_editar.setDisable(selected == null);
                }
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
    
    // === MÉTODOS DE VALIDACIÓN ===

/**
 * Valida si ya existe un tipo de puesto con la descripción dada
 * @param descripcion La descripción a validar
 * @return true si ya existe, false si no existe
 */
    private boolean existeTipoPuesto(String descripcion) {
    if (descripcion == null || descripcion.trim().isEmpty()) {
        return false;
    }
    
    String descripcionLimpia = descripcion.trim().toLowerCase();
    
    return listaTiposPuesto.stream()
            .anyMatch(tipo -> tipo.getDescripcion().toLowerCase().equals(descripcionLimpia));
}

/**
 * Valida si ya existe un local con la descripción dada para el tipo de puesto especificado
 * @param descripcionLocal La descripción del local a validar
 * @param tipoPuesto El tipo de puesto a validar
 * @return true si ya existe, false si no existe
 */
    private boolean existeLocalParaTipo(String descripcionLocal, String tipoPuesto, LocalDetallado localExcluir) {
        if (descripcionLocal == null || descripcionLocal.trim().isEmpty() ||
            tipoPuesto == null || tipoPuesto.trim().isEmpty()) {
            return false;
        }

        String descripcionLimpia = descripcionLocal.trim().toLowerCase();

        return listaLocales.stream()
                .anyMatch(local ->
                    local.getDescripcionLocal().toLowerCase().equals(descripcionLimpia) &&
                    local.getPuesto().equals(tipoPuesto) &&
                    (localExcluir == null || local.getIdLocal() != localExcluir.getIdLocal()) // Excluir el local en edición
                );
    }

/**
 * Obtiene el nombre del tipo de puesto desde un objeto o string
 * @param tipoSeleccionado El objeto seleccionado en el ComboBox
 * @return El nombre del tipo de puesto o null si no es válido
 */
    private String obtenerNombreTipoPuesto(Object tipoSeleccionado) {
    if (tipoSeleccionado == null) {
        return null;
    }
    
    if (tipoSeleccionado instanceof TipoDePuesto) {
        return ((TipoDePuesto) tipoSeleccionado).getDescripcion();
    } else if (tipoSeleccionado instanceof String) {
        return (String) tipoSeleccionado;
    }
    
    return tipoSeleccionado.toString();
}

    // === EVENTOS DE BOTONES ===

    @FXML
private void agregarTipoPuesto(ActionEvent event) {
    TextField campoTexto = txt_nuevo_tipo != null ? txt_nuevo_tipo : tipo_puesto;
    
    if (campoTexto == null) return;
    
    String descripcion = campoTexto.getText().trim();
    
    // Validación básica
    if (descripcion.isEmpty()) {
        mostrarAdvertencia("Campo Requerido", "Debe ingresar una descripción para el tipo de puesto");
        campoTexto.requestFocus();
        return;
    }
    
    // Validación de longitud mínima
    if (descripcion.length() < 3) {
        mostrarAdvertencia("Descripción muy corta", "La descripción debe tener al menos 3 caracteres");
        campoTexto.requestFocus();
        campoTexto.selectAll();
        return;
    }
    
    // Validación de longitud máxima (ajusta según tu BD)
    if (descripcion.length() > 50) {
        mostrarAdvertencia("Descripción muy larga", "La descripción no puede tener más de 50 caracteres");
        campoTexto.requestFocus();
        campoTexto.selectAll();
        return;
    }
    
    // VALIDACIÓN DE DUPLICADO
    if (existeTipoPuesto(descripcion)) {
        mostrarAdvertencia("Tipo de Puesto Duplicado", 
            "Ya existe un tipo de puesto con la descripción: \"" + descripcion + "\"");
        campoTexto.requestFocus();
        campoTexto.selectAll();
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
            
            mostrarInformacion("Éxito", "Tipo de puesto \"" + descripcion + "\" agregado correctamente");
            LOGGER.info("Nuevo tipo de puesto creado: " + descripcion);
        }
    } catch (SQLException e) {
        LOGGER.log(Level.SEVERE, "Error al agregar tipo de puesto", e);
        if (e.getMessage().contains("Duplicate") || e.getMessage().contains("UNIQUE")) {
            mostrarError("Error de Duplicado", "Este tipo de puesto ya existe en la base de datos");
        } else {
            mostrarError("Error de Base de Datos", "No se pudo agregar el tipo de puesto: " + e.getMessage());
        }
    }
}


    // MÉTODO COMPLETO: configurarComboBoxFiltro() - AGREGAR ESTE MÉTODO
    @SuppressWarnings("unchecked")
    private void configurarComboBoxFiltro() {
    if (filtrar_local != null) {
        // Configurar cómo se muestra cada elemento en el ComboBox desplegado
        filtrar_local.setCellFactory(listView -> new ListCell<Object>() {
            @Override
            protected void updateItem(Object item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText("");
                } else if (item instanceof TipoDePuesto) {
                    setText(((TipoDePuesto) item).getDescripcion());
                } else {
                    setText(item.toString());
                }
            }
        });
        
        // Configurar cómo se muestra el elemento seleccionado
        filtrar_local.setButtonCell(new ListCell<Object>() {
            @Override
            protected void updateItem(Object item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText("");
                } else if (item instanceof TipoDePuesto) {
                    setText(((TipoDePuesto) item).getDescripcion());
                } else {
                    setText(item.toString());
                }
            }
        });
        
        // Configurar StringConverter para manejar correctamente la conversión
        filtrar_local.setConverter(new StringConverter<Object>() {
            @Override
            public String toString(Object object) {
                if (object == null) {
                    return "";
                } else if (object instanceof TipoDePuesto) {
                    return ((TipoDePuesto) object).getDescripcion();
                } else {
                    return object.toString();
                }
            }

            @Override
            public Object fromString(String string) {
                // Este método no se usa en ComboBox no editable
                return null;
            }
        });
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

        // Validación básica - descripción vacía
        if (descripcionLocal.isEmpty()) {
            mostrarAdvertencia("Campo Requerido", "Debe ingresar una descripción para el local");
            campoDescripcion.requestFocus();
            return;
        }

        // Validación básica - tipo no seleccionado
        if (tipoSeleccionado == null) {
            mostrarAdvertencia("Campo Requerido", "Debe seleccionar un tipo de puesto");
            campoTipo.requestFocus();
            return;
        }

        // Validación de longitud mínima
        if (descripcionLocal.length() < 3) {
            mostrarAdvertencia("Descripción muy corta", "La descripción del local debe tener al menos 3 caracteres");
            campoDescripcion.requestFocus();
            campoDescripcion.selectAll();
            return;
        }

        // Validación de longitud máxima (ajusta según tu BD)
        if (descripcionLocal.length() > 100) {
            mostrarAdvertencia("Descripción muy larga", "La descripción del local no puede tener más de 100 caracteres");
            campoDescripcion.requestFocus();
            campoDescripcion.selectAll();
            return;
        }

        // Obtener el nombre del tipo de puesto
        String nombreTipoPuesto = obtenerNombreTipoPuesto(tipoSeleccionado);

        if (nombreTipoPuesto == null) {
            mostrarAdvertencia("Error", "Tipo de puesto no válido");
            campoTipo.requestFocus();
            return;
        }

        // VALIDACIÓN DE DUPLICADO (ajustada para modo edición)
        if (existeLocalParaTipo(descripcionLocal, nombreTipoPuesto, localEnEdicion)) { // Pasa localEnEdicion
            mostrarAdvertencia("Local Duplicado",
                "Ya existe un local \"" + descripcionLocal + "\" para el tipo de puesto \"" + nombreTipoPuesto + "\"");
            campoDescripcion.requestFocus();
            campoDescripcion.selectAll();
            return;
        }

        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn != null) {
                Local localAOperar;
                String mensajeExito;
                String logMensaje;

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

                if (modoEdicion && localEnEdicion != null) {
                    // Modo Edición: Actualizar local existente
                    localAOperar = Local.getById(conn, localEnEdicion.getIdLocal()); // Obtener la instancia actual de la BD
                    if (localAOperar == null) {
                        mostrarError("Error de Edición", "El local a editar no se encontró en la base de datos.");
                        return;
                    }
                    localAOperar.setDescripcionLocal(descripcionLocal);
                    localAOperar.setIdPuesto(idTipo);
                    localAOperar.update(conn);
                    mensajeExito = "Local actualizado correctamente";
                    logMensaje = "Local actualizado: " + descripcionLocal + " (ID: " + localEnEdicion.getIdLocal() + ")";
                } else {
                    // Modo Agregar: Crear nuevo local
                    localAOperar = new Local();
                    localAOperar.setIdUsuario(idUsuarioActual);
                    localAOperar.setDescripcionLocal(descripcionLocal);
                    localAOperar.setIdPuesto(idTipo);
                    localAOperar.save(conn);
                    mensajeExito = "Local agregado correctamente";
                    logMensaje = "Nuevo local creado: " + descripcionLocal;
                }

                cargarLocales(); // Recargar la lista de locales
                actualizarEstadisticas();

                // Limpiar campos y restablecer modo
                campoDescripcion.clear();
                campoTipo.setValue(null);
                modoEdicion = false;
                localEnEdicion = null;
                if (btn_agg_salida != null) {
                    btn_agg_salida.setText("Agregar Local");
                }
                 if (btn_cancelar != null) {
                     btn_cancelar.setVisible(false);
                 }

                mostrarInformacion("Éxito", mensajeExito);
                LOGGER.info(logMensaje);

                // Volver a la pestaña de lista de locales
                if (tab_pane != null && tab0 != null) { // Asumiendo que tab0 es la pestaña de lista
                    tab_pane.getSelectionModel().select(tab0);
                }

            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al operar local", e);
            if (e.getMessage().contains("Duplicate") || e.getMessage().contains("UNIQUE")) {
                mostrarError("Error de Duplicado", "Este local ya existe para el tipo de puesto seleccionado");
            } else {
                mostrarError("Error de Base de Datos", "No se pudo operar el local: " + e.getMessage());
            }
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

    private void eliminarcategoria(ActionEvent event) {
        eliminarLocal(event);
    }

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

    @FXML
    private void editarLocal(ActionEvent event) {
        LocalDetallado localSeleccionado = null;

        // Obtener el local seleccionado de la tabla correcta
        if (tabla_locales_detallada != null) {
            localSeleccionado = tabla_locales_detallada.getSelectionModel().getSelectedItem();
        } else if (tabla_locales != null) {
            Object selected = tabla_locales.getSelectionModel().getSelectedItem();
            if (selected instanceof LocalDetallado) {
                localSeleccionado = (LocalDetallado) selected;
            }
        }

        if (localSeleccionado == null) {
            mostrarAdvertencia("Selección Requerida", "Debe seleccionar un local para editar.");
            return;
        }

        // Almacenar el local en edición
        localEnEdicion = localSeleccionado;
        modoEdicion = true;

        // Rellenar los campos del formulario "Agregar Local"
        TextField campoDescripcion = txt_descripcion_local != null ? txt_descripcion_local : descripcion;
        ComboBox<TipoDePuesto> campoTipo = combo_tipo_puesto != null ? combo_tipo_puesto : selec_categoria;

        if (campoDescripcion != null) {
            campoDescripcion.setText(localEnEdicion.getDescripcionLocal());
        }

        if (campoTipo != null) {
            // Buscar el objeto TipoDePuesto correspondiente en la lista de tipos
            TipoDePuesto tipoParaSeleccionar = listaTiposPuesto.stream()
                .filter(t -> t.getDescripcion().equals(localEnEdicion.getPuesto()))
                .findFirst()
                .orElse(null);
            campoTipo.setValue(tipoParaSeleccionar);
        }

        // Cambiar el texto del botón "Agregar Local" a "Actualizar Local"
        if (btn_agg_salida != null) { // Asumiendo que btn_agg_salida es el botón de "Agregar Local"
            btn_agg_salida.setText("Actualizar Local");
        }

        // Mostrar el botón de cancelar edición (si lo tienes)
        if (btn_cancelar != null) {
            btn_cancelar.setVisible(true);
        }

        // Cambiar a la pestaña de "Agregar Local" (si es necesario)
        if (tab_pane != null && tab1 != null) { // Asumiendo que tab1 es la pestaña de agregar/editar
            tab_pane.getSelectionModel().select(tab1);
        }

        mostrarInformacion("Modo Edición", "Editando local: " + localEnEdicion.getDescripcionLocal());
        LOGGER.info("Iniciando edición de local: " + localEnEdicion.getIdLocal());
        
    }

    
    @FXML
    private void cancelarEdicion(ActionEvent event) {
    // 1. Limpiar campos del formulario
        TextField campoDescripcion = txt_descripcion_local != null ? txt_descripcion_local : descripcion;
        ComboBox<TipoDePuesto> campoTipo = combo_tipo_puesto != null ? combo_tipo_puesto : selec_categoria;

        if (campoDescripcion != null) {
            campoDescripcion.clear();
        }
        if (campoTipo != null) {
            campoTipo.setValue(null);
        }

    // 2. Restablecer modo normal (no edición)
    modoEdicion = false;
    localEnEdicion = null;

    // 3. Ocultar el botón "Cancelar" (¡asegúrate de que esté referenciado correctamente!)
    if (btn_cancelar != null) {
        btn_cancelar.setVisible(false);  // <-- ¡Esta línea es clave!
    }

    // 4. Cambiar el texto del botón principal a "Agregar Local"
    if (btn_agg_salida != null) {
        btn_agg_salida.setText("Agregar Local");
    }

    // 5. Redirigir a la pestaña de lista de locales
    if (tab_pane != null && tab0 != null) {
        tab_pane.getSelectionModel().select(tab0);
    }

    mostrarInformacion("Edición cancelada", "No se guardaron los cambios.");
}



}