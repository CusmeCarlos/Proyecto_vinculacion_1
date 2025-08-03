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
} //Fin de la clase
