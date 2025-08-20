/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Database.Servicio_Conexion;
import com.Modelo.ProductoAnadido;
import com.Modelo.ProductoBajoStock;
import com.Modelo.ProductoVendido;
import com.Modelo.Proveedor_frecuente;
import com.Modelo.Venta;
import com.gluonhq.charm.glisten.mvc.View;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;


/**
 * FXML Controller class
 *
 * @author DarkosLaptop
 */
public class Pagina_InicioController implements Initializable {

    @FXML
    private Label label_bienvenido;
    @FXML
    private Button btn_usuarios;
    @FXML
    private Button btn_locales;
    @FXML
    private Button btn_entradas;
    @FXML
    private Button btn_salidas;
    @FXML
    private Button btn_proveedores1;
    @FXML
    private Button btn_productos1;
    @FXML
    private TableView<ProductoVendido> table_productos_vendidos;
    @FXML
    private TableColumn<ProductoVendido, String> colum_titulo;
    @FXML
    private TableColumn<ProductoVendido, Double> colum_total_vendido;
    @FXML
    private TableColumn<ProductoVendido, Integer> colum_cantidad_total;
    @FXML
    private TableView<Venta> table_ultimas_ventas;
    @FXML
    private TableColumn<Venta, String> colum_titulo_ventas;
    @FXML
    private TableColumn<Venta, String> colum_fecha_ventas;
    @FXML
    private TableColumn<Venta, Double> colum_venta_total;
    @FXML
    private TableView<ProductoAnadido> table_productos_anadidos;
    @FXML
    private TableColumn<ProductoAnadido, String> colum_nombre;
    @FXML
    private TableColumn<ProductoAnadido, String> colum_categoria;
    @FXML
    private TableColumn<ProductoAnadido, String> colum_fecha_anadidos;
    @FXML
    private TableColumn<ProductoAnadido, Double> colum_precio_anadidos;
    @FXML
    private TableView<ProductoVendido> table_productos_menos_vendidos;
    @FXML
    private TableColumn<ProductoVendido, String> colum_titulo_vendidos;
    @FXML
    private TableColumn<ProductoVendido, Double> colum_total_vendido_menos;
    @FXML
    private TableColumn<ProductoVendido, Integer> colum_cantidad_total_productos;
    @FXML
    private TableView<ProductoBajoStock> table_productos_bajos_stock;
    @FXML
    private TableColumn<ProductoBajoStock, String> colum_titulo_bajos;
    @FXML
    private TableColumn<ProductoBajoStock, Integer> colum_stock_bajos;
    @FXML
    private TableView<Proveedor_frecuente> table_proveedores_frecuentes;
    @FXML
    private TableColumn<Proveedor_frecuente, String> colum_nombre_proveedores;
    @FXML
    private TableColumn<Proveedor_frecuente, String> colum_telefono_proveedores;
    @FXML
    private TableColumn<Proveedor_frecuente, String> colum_correo_proveedores;
    @FXML
    private View Inicio;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Configurar las columnas para productos vendidos
        colum_titulo.setCellValueFactory(cellData -> cellData.getValue().getNombreProductoProperty());
        colum_cantidad_total.setCellValueFactory(cellData -> cellData.getValue().getCantidadVendidaProperty().asObject());
        colum_total_vendido.setCellValueFactory(cellData -> cellData.getValue().getTotalVendidoProperty().asObject());

        // Configurar las columnas para últimas ventas
        colum_titulo_ventas.setCellValueFactory(cellData -> cellData.getValue().getTituloProperty());
        colum_fecha_ventas.setCellValueFactory(cellData -> cellData.getValue().getFechaProperty());
        colum_venta_total.setCellValueFactory(cellData -> cellData.getValue().getVentaTotalProperty().asObject());

        // Configurar las columnas para proveedores frecuentes
        colum_nombre_proveedores.setCellValueFactory(cellData -> cellData.getValue().getNombreProperty());
        colum_telefono_proveedores.setCellValueFactory(cellData -> cellData.getValue().getTelefonoProperty());
        colum_correo_proveedores.setCellValueFactory(cellData -> cellData.getValue().getCorreoProperty());
        
        // Configurar las columnas para productos añadidos
        colum_nombre.setCellValueFactory(cellData -> cellData.getValue().getNombreProperty());
        colum_categoria.setCellValueFactory(cellData -> cellData.getValue().getCategoriaProperty());
        colum_fecha_anadidos.setCellValueFactory(cellData -> cellData.getValue().getFechaAnadidoProperty());
        colum_precio_anadidos.setCellValueFactory(cellData -> cellData.getValue().getPrecioProperty().asObject());
        
        // Configurar las columnas para productos menos vendidos
        colum_titulo_vendidos.setCellValueFactory(cellData -> cellData.getValue().getNombreProductoProperty());
        colum_cantidad_total_productos.setCellValueFactory(cellData -> cellData.getValue().getCantidadVendidaProperty().asObject());
        colum_total_vendido_menos.setCellValueFactory(cellData -> cellData.getValue().getTotalVendidoProperty().asObject());
        
        // Configurar las columnas para productos bajos en stock
        colum_titulo_bajos.setCellValueFactory(cellData -> cellData.getValue().getNombreProductoProperty());
        colum_stock_bajos.setCellValueFactory(cellData -> cellData.getValue().getStockProperty().asObject()); // Utiliza `asObject()` para valores numéricos
        
        // Cargar los datos en las tablas
        cargarProductosVendidos();
        cargarUltimasVentas();
        cargarProveedoresFrecuentes();
        
        cargarProductosAnadidos();
        cargarProductosMenosVendidos();
        cargarProductosBajosStock();
    }
    
    private void cargarProductosVendidos() {
        ObservableList<ProductoVendido> productosVendidos = Servicio_Conexion.loadProductosVendidos();
        table_productos_vendidos.setItems(productosVendidos);
    }

    private void cargarUltimasVentas() {
        ObservableList<Venta> ventas = Servicio_Conexion.loadUltimasVentas();
        table_ultimas_ventas.setItems(ventas);
    }

    private void cargarProveedoresFrecuentes() {
        ObservableList<Proveedor_frecuente> proveedores = Servicio_Conexion.loadProveedoresFrecuentes();
        table_proveedores_frecuentes.setItems(proveedores);
    }
    
    private void cargarProductosAnadidos() {
        ObservableList<ProductoAnadido> productoAnadido = Servicio_Conexion.loadProductosAnadidos(); // Cargar los productos añadidos desde la base de datos
        table_productos_anadidos.setItems(productoAnadido); 
    }
    
    private void cargarProductosMenosVendidos() {
        ObservableList<ProductoVendido> productosMenosVendidos = Servicio_Conexion.loadProductosMenosVendidos();
        table_productos_menos_vendidos.setItems(productosMenosVendidos);
    }
    
    private void cargarProductosBajosStock() {
        ObservableList<ProductoBajoStock> productosBajosStock = Servicio_Conexion.loadProductosBajosStock(); // Cargar los productos con bajo stock desde la base de datos
        table_productos_bajos_stock.setItems(productosBajosStock);
    }

    @FXML
    private void acc_agg_usuarios(ActionEvent event) {
        try {
        // Cargar la página de Usuarios
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Usuarios.fxml"));
        Parent usuariosPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(usuariosPage, "Usuarios");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) usuariosPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Usuarios" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab1".equals(tab.getId())) {  // fx:id del Tab "Usuarios"
                    // Seleccionar el Tab "Usuarios"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }

            // Buscar el TabPane secundario dentro del Tab "Usuarios"
            Tab tabUsuarios = tabPanePrincipal.getSelectionModel().getSelectedItem(); // Seleccionar el tab actual

            if (tabUsuarios != null) {
                TabPane tabPaneSecundario = (TabPane) tabUsuarios.getContent().lookup("#tab_pane2");  // fx:id del TabPane secundario

                if (tabPaneSecundario != null) {
                    // Buscar el Tab "Agregar Usuario" dentro del TabPane secundario
                    for (Tab tab : tabPaneSecundario.getTabs()) {
                        if ("Agg_Usuario".equals(tab.getId())) {  // fx:id del Tab "Agregar Usuario"
                            // Seleccionar el Tab "Agregar Usuario"
                            tabPaneSecundario.getSelectionModel().select(tab);
                            break;
                        }
                    }
                } else {
                    System.out.println("No se encontró el TabPane secundario 'tab_pane2'.");
                }
            } else {
                System.out.println("No se encontró el Tab 'Usuarios'.");
            }

        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    private void acc_agg_locales(ActionEvent event) {
        try {
        // Cargar la página de Locales
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Locales.fxml"));
        Parent localesPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(localesPage, "Locales");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) localesPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Agregar Local" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab1".equals(tab.getId())) {  // fx:id del Tab "Agregar Local"
                    // Seleccionar el Tab "Agregar Local"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }
        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
        
    }

    @FXML
    private void acc_agg_entradas(ActionEvent event) {
        try {
        // Cargar la página de Entradas
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLEntrdda.fxml"));
        Parent entradasPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(entradasPage, "Entradas");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) entradasPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Entradas" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab1".equals(tab.getId())) {  // fx:id del Tab "Entradas"
                    // Seleccionar el Tab "Entradas"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }

            // Buscar el TabPane secundario dentro del Tab "Entradas"
            Tab tabEntradas = tabPanePrincipal.getSelectionModel().getSelectedItem(); // Seleccionar el tab actual

            if (tabEntradas != null) {
                TabPane tabPaneSecundario = (TabPane) tabEntradas.getContent().lookup("#TabEntrada");  // fx:id del TabPane secundario

                if (tabPaneSecundario != null) {
                    // Buscar el Tab "Agregar Entradas" dentro del TabPane secundario
                    for (Tab tab : tabPaneSecundario.getTabs()) {
                        if ("TabAgregarEntrada".equals(tab.getId())) {  // fx:id del Tab "Agregar Entradas"
                            // Seleccionar el Tab "Agregar Entradas"
                            tabPaneSecundario.getSelectionModel().select(tab);
                            break;
                        }
                    }
                } else {
                    System.out.println("No se encontró el TabPane secundario 'TabEntrada'.");
                }
            } else {
                System.out.println("No se encontró el Tab 'Entradas'.");
            }

        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    private void acc_agg_salidas(ActionEvent event) {
        try {
        // Cargar la página de Salidas
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLSalida.fxml"));
        Parent salidasPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(salidasPage, "Salidas");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) salidasPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Agregar Salidas" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab1".equals(tab.getId())) {  // fx:id del Tab "Agregar Salidas"
                    // Seleccionar el Tab "Agregar Salidas"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }
        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    private void acc_agg_proveedores(ActionEvent event) {
        try {
        // Cargar la página de Entradas (FXMLEntradda.fxml)
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLEntrdda.fxml"));
        Parent entradasPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(entradasPage, "Entradas");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) entradasPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Proveedores" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab0".equals(tab.getId())) {  // fx:id del Tab "Proveedores"
                    // Seleccionar el Tab "Proveedores"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }

            // Buscar el TabPane secundario dentro del Tab "Proveedores"
            Tab tabProveedores = tabPanePrincipal.getSelectionModel().getSelectedItem(); // Seleccionar el tab actual

            if (tabProveedores != null) {
                TabPane tabPaneSecundario = (TabPane) tabProveedores.getContent().lookup("#TabProveedor");  // fx:id del TabPane secundario

                if (tabPaneSecundario != null) {
                    // Buscar el Tab "Agregar Proveedor" dentro del TabPane secundario
                    for (Tab tab : tabPaneSecundario.getTabs()) {
                        if ("TabAgregarProveedor".equals(tab.getId())) {  // fx:id del Tab "Agregar Proveedor"
                            // Seleccionar el Tab "Agregar Proveedor"
                            tabPaneSecundario.getSelectionModel().select(tab);
                            break;
                        }
                    }
                } else {
                    System.out.println("No se encontró el TabPane secundario 'TabProveedor'.");
                }
            } else {
                System.out.println("No se encontró el Tab 'Proveedores'.");
            }

        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
    }

    @FXML
    private void acc_agg_productos(ActionEvent event) {
        try {
        // Cargar la página de Productos
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Productos.fxml"));
        Parent productosPage = loader.load();

        // Llamar al método de Interfaz_baseController
        Interfaz_baseController.getInstance().cargarPaginaEnDynamicCenter(productosPage, "Productos");

        // Buscar el TabPane principal (tab_pane)
        TabPane tabPanePrincipal = (TabPane) productosPage.lookup("#tab_pane"); // fx:id del TabPane principal

        if (tabPanePrincipal != null) {
            // Buscar el Tab "Productos" dentro del TabPane principal
            for (Tab tab : tabPanePrincipal.getTabs()) {
                if ("tab1".equals(tab.getId())) {  // fx:id del Tab "Productos"
                    // Seleccionar el Tab "Productos"
                    tabPanePrincipal.getSelectionModel().select(tab);
                    break;  // Salir del bucle una vez encontrado
                }
            }

            // Buscar el TabPane secundario dentro del Tab "Productos"
            Tab tabProductos = tabPanePrincipal.getSelectionModel().getSelectedItem(); // Seleccionar el tab actual

            if (tabProductos != null) {
                TabPane tabPaneSecundario = (TabPane) tabProductos.getContent().lookup("#tab_pane2");  // fx:id del TabPane secundario

                if (tabPaneSecundario != null) {
                    // Buscar el Tab "Agregar Producto" dentro del TabPane secundario
                    for (Tab tab : tabPaneSecundario.getTabs()) {
                        if ("Agregar_Producto".equals(tab.getId())) {  // fx:id del Tab "Agregar Producto"
                            // Seleccionar el Tab "Agregar Producto"
                            tabPaneSecundario.getSelectionModel().select(tab);
                            break;
                        }
                    }
                } else {
                    System.out.println("No se encontró el TabPane secundario 'tab_pane2'.");
                }
            } else {
                System.out.println("No se encontró el Tab 'Productos'.");
            }

        } else {
            System.out.println("No se encontró el TabPane principal 'tab_pane'.");
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    


    
} //Fin de la clase
