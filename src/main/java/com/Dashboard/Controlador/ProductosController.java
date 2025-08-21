/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Database.Servicio_Conexion;
import com.Modelo.Categoria;
import com.Modelo.Producto;
import com.Modelo.TipoDeMaterial;
import com.gluonhq.charm.glisten.mvc.View;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import com.gluonhq.charm.glisten.control.Snackbar;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.Event;
import javafx.scene.control.Alert;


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
    private TableView<Categoria> tabla_lis_categoria;
    @FXML
    private TableColumn<Categoria, String> colum_categoria;
    @FXML
    private TableView<TipoDeMaterial> tabla_tipo_material;
    @FXML
    private TableColumn<TipoDeMaterial, String> colum_material;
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
    private ComboBox<Categoria> selec_tipo_puesto;
    @FXML
    private TextField ingrese_descripcion;
    @FXML
    private Button btn_agg_mater;
    @FXML
    private Tab lista_tab;
    @FXML
    private ComboBox<String> filtrar_Producto;
    @FXML
    private TableColumn<Producto, String> colum_producto;
    @FXML
    private TableColumn<Producto, Producto> colum_precio_u;
    @FXML
    private TableColumn<Producto, Double> colum_precio;
    @FXML
    private TableColumn<Producto, Integer> colum_stock;
    @FXML
    private TableColumn<Producto, Double> colum_iva;
    @FXML
    private TableColumn<Producto, Double> colum_precio_i;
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
    private ComboBox<TipoDeMaterial> seleccion_material;
    @FXML
    private TextField ingrese_iva;
    @FXML
    private TextField ingrese_precioiNICIAL;
    @FXML
    private ComboBox<String> selec_estado;
    @FXML
    private Button btn_agg_producto;
    @FXML
    private TableColumn<Categoria, Integer> colum_num_categoria;
    @FXML
    private Button btn_eliminar_categoria;
    @FXML
    private Button btn_editar_categoria;
    @FXML
    private TableColumn<TipoDeMaterial, Integer> colum_num_material;
    @FXML
    private TableView<Producto> table_Lista_de_productos;
    @FXML
    private TableColumn<Producto, Integer> colum_num_producto;
    @FXML
    private Button btn_eliminar_producto;
    @FXML
    private Button btn_editar_producto;
    @FXML
    private TabPane tab_pane2;
    @FXML
    private ComboBox<String> filtrar_categorias;
    @FXML
    private ComboBox<String> filtrar_material;
    
    private ObservableList<Categoria> categorias;
    private ObservableList<TipoDeMaterial> tipoDeMaterial;
    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            // Inicializar ComboBox con las opciones de filtrado
            filtrar_categorias.setItems(FXCollections.observableArrayList("Todos", "Activos", "Inactivos"));
            filtrar_material.setItems(FXCollections.observableArrayList("Todos", "Activos", "Inactivos"));
            
            // Inicializar las columnas de la tabla
            colum_num_categoria.setCellValueFactory(new PropertyValueFactory<>("idCategoria"));
            colum_categoria.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
            
            colum_num_material.setCellValueFactory(new PropertyValueFactory<>("idTM"));
            colum_material.setCellValueFactory(new PropertyValueFactory<>("descripcionTp"));
            
            // Cargar y filtrar los datos
            cargarCategorias();
            cargarTipoDeMaterial();
            cargarCategoriasCombo();
            
            // Escuchar cambios en los ComboBox
            filtrar_categorias.setOnAction(this::filtrarCategorias);
            filtrar_material.setOnAction(this::filtrarTipoMaterial);
            
            // Cargar las opciones del ComboBox
            filtrar_Producto.getItems().addAll("Todos", "Activos", "Inactivos");
            
            // Cargar los productos con filtro "Todos" por defecto
            cargarProductos("Todos");
            
            // Agregar el listener al ComboBox para manejar la selección de opciones
            filtrar_Producto.setOnAction(this::filtrarProductos);
            
             // Cargar los tipos de material activos
            //cargarTiposDeMaterial();

            // Inicializar el ComboBox de estado
            inicializarEstadoComboBox();
            
            // Configuración de las columnas
            colum_num_producto.setCellValueFactory(new PropertyValueFactory<>("idProducto"));
            colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
            colum_precio_u.setCellValueFactory(new PropertyValueFactory<>("precioUnitario"));
            colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
            colum_stock.setCellValueFactory(new PropertyValueFactory<>("stock"));
            colum_iva.setCellValueFactory(new PropertyValueFactory<>("iva"));
            colum_precio_i.setCellValueFactory(new PropertyValueFactory<>("precioInicial"));
        } catch (SQLException ex) {
            Logger.getLogger(ProductosController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    

    @FXML
    private void eliminarcategoria(ActionEvent event) {
       Categoria categoriaSeleccionada = tabla_lis_categoria.getSelectionModel().getSelectedItem();

    if (categoriaSeleccionada != null) {
        // Obtener la conexión a la base de datos
        try (Connection conn = Servicio_Conexion.conectar()) {
            int nuevoEstado = categoriaSeleccionada.getEstado() == 1 ? 0 : 1;  // Cambiar el estado

            // Actualizar el estado de la categoría seleccionada (activo/inactivo)
            String sql = "UPDATE Categoria SET Estado = ? WHERE Id_categoria = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, nuevoEstado);
                ps.setInt(2, categoriaSeleccionada.getIdCategoria());
                ps.executeUpdate();
            }

            // Recargar la lista de categorías
            recargarCategorias();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    } else {
        // Si no se ha seleccionado ninguna categoría
        System.out.println("Debe seleccionar una categoría para eliminar.");
    }
    }

    @FXML
    private void editarcategoria(ActionEvent event) {
        
        
    }

    @FXML
    private void eliminarmaterial(ActionEvent event) {
        TipoDeMaterial materialSeleccionado = tabla_tipo_material.getSelectionModel().getSelectedItem();

    if (materialSeleccionado != null) {
        // Obtener la conexión a la base de datos
        try (Connection conn = Servicio_Conexion.conectar()) {
            int nuevoEstado = materialSeleccionado.getEstado() == 1 ? 0 : 1;  // Cambiar el estado

            // Actualizar el estado del tipo de material seleccionado (activo/inactivo)
            String sql = "UPDATE Tipo_de_Material SET Estado = ? WHERE Id_TM = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, nuevoEstado);
                ps.setInt(2, materialSeleccionado.getIdTM());
                ps.executeUpdate();
            }

            // Recargar la lista de tipos de material
            cargarMateriales();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    } else {
        // Si no se ha seleccionado ningún material
        System.out.println("Debe seleccionar un material para eliminar.");
    }
    }

    @FXML
    private void editarmaterial(ActionEvent event) {
    }

    @FXML
    private void acc_filtrar_categorias(ActionEvent event) {
    }

    @FXML
    private void acc_filtrar_material(ActionEvent event) {
    }

    @FXML
    private void acc_selecciona_categoria(ActionEvent event) {
    }
    
    // Cargar categorías desde la base de datos
    private void cargarCategorias() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            List<Categoria> listaCategorias = Categoria.getAll(conn);
            categorias = FXCollections.observableArrayList(listaCategorias);
            tabla_lis_categoria.setItems(categorias); // Poner datos en la tabla
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Filtrar categorías según la selección en ComboBox
    private void filtrarCategorias(ActionEvent event) {
        String filtro = filtrar_categorias.getValue();
        ObservableList<Categoria> categoriasFiltradas;

        try (Connection conn = Servicio_Conexion.conectar()) {
            if (filtro.equals("Todos")) {
                categoriasFiltradas = FXCollections.observableArrayList(Categoria.getAll(conn));
            } else if (filtro.equals("Activos")) {
                categoriasFiltradas = FXCollections.observableArrayList(Categoria.getAll(conn)); // Filtrar por estado activo (1)
                categoriasFiltradas.removeIf(categoria -> categoria.getEstado() != 1);
            } else {
                categoriasFiltradas = FXCollections.observableArrayList(Categoria.getAll(conn)); // Filtrar por estado inactivo (0)
                categoriasFiltradas.removeIf(categoria -> categoria.getEstado() != 0);
            }
            tabla_lis_categoria.setItems(categoriasFiltradas);  // Actualizar tabla con las categorías filtradas
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Cargar tipos de material desde la base de datos
    private void cargarTipoDeMaterial() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            List<TipoDeMaterial> listaTipoDeMaterial = TipoDeMaterial.getAll(conn);
            tipoDeMaterial = FXCollections.observableArrayList(listaTipoDeMaterial);
            tabla_tipo_material.setItems(tipoDeMaterial); // Poner datos en la tabla
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Filtrar tipo de material según la selección en ComboBox
    private void filtrarTipoMaterial(ActionEvent event) {
        String filtro = filtrar_material.getValue();
        ObservableList<TipoDeMaterial> tipoDeMaterialFiltrado;

        try (Connection conn = Servicio_Conexion.conectar()) {
            if (filtro.equals("Todos")) {
                tipoDeMaterialFiltrado = FXCollections.observableArrayList(TipoDeMaterial.getAll(conn));
            } else if (filtro.equals("Activos")) {
                tipoDeMaterialFiltrado = FXCollections.observableArrayList(TipoDeMaterial.getAll(conn)); // Filtrar por estado activo (1)
                tipoDeMaterialFiltrado.removeIf(tipo -> tipo.getEstado() != 1);
            } else {
                tipoDeMaterialFiltrado = FXCollections.observableArrayList(TipoDeMaterial.getAll(conn)); // Filtrar por estado inactivo (0)
                tipoDeMaterialFiltrado.removeIf(tipo -> tipo.getEstado() != 0);
            }
            tabla_tipo_material.setItems(tipoDeMaterialFiltrado);  // Actualizar tabla con los tipos de material filtrados
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para recargar las categorías
private void recargarCategorias() {
    try (Connection conn = Servicio_Conexion.conectar()) {
        List<Categoria> categorias = Categoria.getAll(conn);
        // Filtrar las categorías según el estado seleccionado en el ComboBox
        ObservableList<Categoria> categoriasFiltradas = FXCollections.observableArrayList();
        
        // Aquí filtras las categorías activas o inactivas según lo que esté seleccionado
        String filtroSeleccionado = filtrar_categorias.getSelectionModel().getSelectedItem();

        for (Categoria categoria : categorias) {
            if ("Activos".equals(filtroSeleccionado) && categoria.getEstado() == 1) {
                categoriasFiltradas.add(categoria);
            } else if ("Inactivos".equals(filtroSeleccionado) && categoria.getEstado() == 0) {
                categoriasFiltradas.add(categoria);
            } else if ("Todos".equals(filtroSeleccionado)) {
                categoriasFiltradas.add(categoria);
            }
        }

        // Asignar la lista filtrada a la tabla
        tabla_lis_categoria.setItems(categoriasFiltradas);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

// Método para recargar los tipos de material
private void cargarMateriales() {
    try (Connection conn = Servicio_Conexion.conectar()) {
        List<TipoDeMaterial> materiales = TipoDeMaterial.getAll(conn);
        // Filtrar los tipos de material según el estado seleccionado en el ComboBox
        ObservableList<TipoDeMaterial> materialesFiltrados = FXCollections.observableArrayList();
        
        // Aquí filtras los tipos de material activos o inactivos según lo que esté seleccionado
        String filtroSeleccionado = filtrar_material.getSelectionModel().getSelectedItem();

        for (TipoDeMaterial material : materiales) {
            if ("Activos".equals(filtroSeleccionado) && material.getEstado() == 1) {
                materialesFiltrados.add(material);
            } else if ("Inactivos".equals(filtroSeleccionado) && material.getEstado() == 0) {
                materialesFiltrados.add(material);
            } else if ("Todos".equals(filtroSeleccionado)) {
                materialesFiltrados.add(material);
            }
        }

        // Asignar la lista filtrada a la tabla
        tabla_tipo_material.setItems(materialesFiltrados);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    @FXML
    private void acc_agrega_categoria(ActionEvent event) {
        String nombreCategoria = ingrese_nom_puesto.getText(); // Obtener el texto del TextField

    if (nombreCategoria != null && !nombreCategoria.isEmpty()) {
        try (Connection conn = Servicio_Conexion.conectar()) {
            // Crear una nueva categoría y guardarla en la base de datos
            Categoria nuevaCategoria = new Categoria();
            nuevaCategoria.setDescripcion(nombreCategoria); // Asignar la descripción
            nuevaCategoria.setEstado(1); // Por defecto, la categoría está activa (estado = 1)

            // Guardar la categoría en la base de datos
            nuevaCategoria.save(conn);
            
            // Crear el snackbar y mostrar el mensaje
            Snackbar snackbar = new Snackbar("Categoría agregada con éxito");
            snackbar.show();

            // Actualizar la tabla para mostrar la nueva categoría
            recargarCategorias();
            cargarCategoriasCombo();

            // Limpiar el campo de texto después de agregar la categoría
            ingrese_nom_puesto.clear();

        } catch (SQLException e) {
            e.printStackTrace();
            // Mostrar un mensaje de error
            Snackbar snackbar = new Snackbar("Error al agregar la categoría");
            snackbar.show();
        }
    } else {
        // Mostrar mensaje cuando el nombre de la categoría está vacío
        Snackbar snackbar = new Snackbar("El nombre de la categoría no puede estar vacío");
        snackbar.show();
    }
    }

    @FXML
    private void acc_agrega_material(ActionEvent event) {
        // Obtener los valores del ComboBox y del TextField
        Categoria categoriaSeleccionada = selec_tipo_puesto.getValue();
        String descripcion = ingrese_descripcion.getText();

        if (categoriaSeleccionada != null && descripcion != null && !descripcion.isEmpty()) {
            try (Connection conn = Servicio_Conexion.conectar()) {
                // Crear y guardar el nuevo tipo de material
                TipoDeMaterial tipoMaterial = new TipoDeMaterial();
                tipoMaterial.setIdCategoria(categoriaSeleccionada.getIdCategoria());
                tipoMaterial.setDescripcionTp(descripcion);
                tipoMaterial.save(conn);  // Guardar en la base de datos

                // Limpiar el campo de descripción
                ingrese_descripcion.clear();
                
                 // Recargar la lista de tipo de material activos en la tabla
                 //cargarTipoMaterialActivo();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            // Mostrar un mensaje de advertencia si faltan campos
        }
    }
    
    // Método para cargar las categorías activas en el ComboBox
    private void cargarCategoriasCombo() {
        ObservableList<Categoria> categoriasActivas = FXCollections.observableArrayList();
        try (Connection conn = Servicio_Conexion.conectar()) {
            // Obtener todas las categorías activas
            for (Categoria categoria : Categoria.getAll(conn)) {
                if (categoria.getEstado() == 1) {  // Filtrar solo las categorías activas
                    categoriasActivas.add(categoria);
                }
            }
            selec_tipo_puesto.setItems(categoriasActivas);  // Cargar las categorías activas en el ComboBox
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Método para cargar los tipos de material activos en la tabla
    private void cargarTipoMaterialActivo() {
        ObservableList<TipoDeMaterial> materialesActivos = FXCollections.observableArrayList();
        try (Connection conn = Servicio_Conexion.conectar()) {
            // Cargar los tipos de material activos desde la base de datos
            for (TipoDeMaterial tipoMaterial : TipoDeMaterial.getAll(conn)) {
                if (tipoMaterial.getEstado() == 1) {  // Solo mostrar los materiales activos
                    materialesActivos.add(tipoMaterial);
                }
            }
            tabla_tipo_material.setItems(materialesActivos);  // Cargar los tipos de material en la tabla
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
     // Método para cargar productos desde la base de datos
    public void cargarProductos(String filtro) throws SQLException {
        // Limpiar la lista antes de llenarla
        listaProductos.clear();

        String sql = "SELECT Id_producto, Nombre_producto, Precio_unitario, Precio, Stock, Id_TM, IVA, Precio_inicial, Estado FROM Productos";
        
        // Filtrar la consulta según el valor del comboBox
        if (filtro.equals("Activos")) {
            sql += " WHERE Estado = 1";
        } else if (filtro.equals("Inactivos")) {
            sql += " WHERE Estado = 0";
        }

        try (Connection conn = Servicio_Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Crear un objeto Producto y agregarlo a la lista
                Producto producto = new Producto(
                        rs.getInt("Id_producto"),
                        rs.getInt("Stock"),
                        rs.getInt("Estado"),
                        rs.getString("Nombre_producto"),
                        rs.getDouble("Precio_unitario"),
                        rs.getDouble("Precio"),
                        rs.getDouble("IVA"),
                        rs.getDouble("Precio_inicial"),
                        rs.getInt("Id_TM")
                );
                listaProductos.add(producto);
            }
        }

        // Asignar la lista al TableView
        table_Lista_de_productos.setItems(listaProductos);
    }

    @FXML
    private void filtrarProductos(ActionEvent event) {
        String filtroSeleccionado = filtrar_Producto.getValue();  // Obtener el valor del ComboBox

    try (Connection conn = Servicio_Conexion.conectar()) {
        List<Producto> productosList = new ArrayList<>();

        // Filtrar según la selección del ComboBox
        if ("Activos".equals(filtroSeleccionado)) {
            productosList = Producto.getProductosPorEstado(conn, 1);  // Obtener solo los activos
        } else if ("Inactivos".equals(filtroSeleccionado)) {
            productosList = Producto.getProductosPorEstado(conn, 0);  // Obtener solo los inactivos
        } else {
            productosList = Producto.getAll(conn);  // Obtener todos los productos
        }

        // Convertir la lista de productos en ObservableList para la tabla
        ObservableList<Producto> productosObservable = FXCollections.observableArrayList(productosList);

        // Asignar la lista filtrada a la tabla
        table_Lista_de_productos.setItems(productosObservable);

    } catch (SQLException e) {
        e.printStackTrace();
    }
        
    }

    @FXML
    private void eliminarproducto(ActionEvent event) {
         // Obtener el producto seleccionado en la tabla
    Producto productoSeleccionado = table_Lista_de_productos.getSelectionModel().getSelectedItem();

    if (productoSeleccionado != null) {
        // Obtener el estado actual del producto (1 = activo, 0 = inactivo)
        int estadoActual = productoSeleccionado.getEstado();

        // Verificar si el producto está activo o inactivo y actualizarlo
        int nuevoEstado = (estadoActual == 1) ? 0 : 1;  // Cambiar de 1 (activo) a 0 (inactivo) o viceversa

        // Actualizar el estado del producto en la base de datos
        try (Connection conn = Servicio_Conexion.conectar()) {
            // Cambiar el estado del producto
            productoSeleccionado.setEstado(nuevoEstado);
            productoSeleccionado.update(conn);  // Actualizar el producto en la base de datos

            // Mensaje de éxito
            String mensaje = (nuevoEstado == 1) ? "Producto activado con éxito." : "Producto desactivado con éxito.";
            mostrarMensaje(mensaje);  // Mostrar mensaje al usuario

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Refrescar las listas de productos
        cargarProductos();  // Asumiendo que tienes un método para cargar los productos de la base de datos
    } else {
        // Mostrar un mensaje si no hay producto seleccionado
        mostrarMensaje("Seleccione un producto para eliminar.");
    }
    }
    
    private void mostrarMensaje(String mensaje) {
    // Aquí se puede usar un Alert o Snackbar según prefieras
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Información");
    alert.setHeaderText(null);
    alert.setContentText(mensaje);
    alert.showAndWait();
}
    
    private void cargarProductos() {
    try (Connection conn = Servicio_Conexion.conectar()) {
        // Cargar productos activos
        List<Producto> productosActivosList = Producto.getProductosPorEstado(conn, 1);
        ObservableList<Producto> productosActivos = FXCollections.observableArrayList(productosActivosList);
        table_Lista_de_productos.setItems(productosActivos);

        // Cargar productos inactivos (si tienes una tabla separada para productos inactivos)
        List<Producto> productosInactivosList = Producto.getProductosPorEstado(conn, 0);
        ObservableList<Producto> productosInactivos = FXCollections.observableArrayList(productosInactivosList);
        
        // Si necesitas mostrar los productos inactivos en una tabla separada, puedes hacerlo aquí
        // e.g., table_Lista_de_productos_inactivos.setItems(productosInactivos);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    @FXML
    private void acc_agrega_producto(ActionEvent event) {
        // Obtener los valores de los campos
    String nombreProducto = ingrese_nom.getText();
    double precioUnitario = 0;
    double precioBase = 0;
    double iva = 0;
    double precioInicial = 0;
    int stock = 0;

    // Convertir los valores de los TextField a sus respectivos tipos
    try {
        precioUnitario = Double.parseDouble(ingrese_precioUni.getText());
        precioBase = Double.parseDouble(ingrese_precio_base.getText());
        iva = Double.parseDouble(ingrese_iva.getText());
        precioInicial = Double.parseDouble(ingrese_precioiNICIAL.getText());
        stock = Integer.parseInt(ingrese_stock.getText());
    } catch (NumberFormatException e) {
        // Mostrar error si alguna de las conversiones falla
        mostrarMensaje("Por favor, ingrese valores numéricos válidos en los campos de precio y stock.");
        return;
    }

    // Obtener el tipo de material seleccionado
    TipoDeMaterial tipoDeMaterialSeleccionado = (TipoDeMaterial) seleccion_material.getValue();

    // Obtener el estado seleccionado
    String estadoSeleccionado = (String) selec_estado.getValue();
    int estado = "Activo".equals(estadoSeleccionado) ? 1 : 0;

    if (nombreProducto == null || nombreProducto.isEmpty() || tipoDeMaterialSeleccionado == null) {
        // Verificar que todos los campos necesarios estén llenos
        mostrarMensaje("Por favor, complete todos los campos.");
        return;
    }

    // Guardar el producto en la base de datos
    try (Connection conn = Servicio_Conexion.conectar()) {
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombreProducto(nombreProducto);
        nuevoProducto.setPrecioUnitario(precioUnitario);
        nuevoProducto.setPrecio(precioBase);
        nuevoProducto.setIva(iva);
        nuevoProducto.setPrecioInicial(precioInicial);
        nuevoProducto.setStock(stock);
        nuevoProducto.setIdTM(tipoDeMaterialSeleccionado.getIdTM());
        nuevoProducto.setEstado(estado);

        // Guardar el producto en la base de datos
        nuevoProducto.save(conn);  // Asumiendo que tienes un método save en la clase Producto

        // Mostrar mensaje de éxito
        mostrarMensaje("Producto agregado con éxito.");

        // Limpiar los campos después de agregar el producto
        ingrese_nom.clear();
        ingrese_precioUni.clear();
        ingrese_precio_base.clear();
        ingrese_iva.clear();
        ingrese_precioiNICIAL.clear();
        ingrese_stock.clear();
        seleccion_material.getSelectionModel().clearSelection();
        selec_estado.getSelectionModel().clearSelection();

        // Actualizar la lista de productos
        cargarProductos("Todos");  // Asumiendo que tienes un método para cargar los productos

    } catch (SQLException e) {
        e.printStackTrace();
        mostrarMensaje("Error al agregar el producto.");
    }
    }
    
    // Método para cargar los tipos de material activos en el ComboBox
private void cargarTiposDeMaterial() {
    try (Connection conn = Servicio_Conexion.conectar()) {
        List<TipoDeMaterial> tiposDeMaterial = TipoDeMaterial.getAllActivos(conn);  // Asumiendo que tienes un método para obtener solo los activos
        ObservableList<TipoDeMaterial> observableTiposDeMaterial = FXCollections.observableArrayList(tiposDeMaterial);
        seleccion_material.setItems(observableTiposDeMaterial);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

// Método para inicializar el ComboBox de estado con "Activo" e "Inactivo"
private void inicializarEstadoComboBox() {
    selec_estado.setItems(FXCollections.observableArrayList("Activo", "Inactivo"));
}

    @FXML
    private void acc_lista_material(ActionEvent event) {
        
    }

    @FXML
    private void acc_agrega_producto_tab(Event event) {
        cargarTiposDeMaterial();
    }



    
    

    
        
} //Fin 
