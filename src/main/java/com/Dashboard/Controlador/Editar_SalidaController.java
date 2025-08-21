package com.Dashboard.Controlador;

import com.Modelo.DetalleSalida;
import com.Modelo.SalidaDetallada;
import com.Modelo.Producto;
import com.Modelo.Salida;
import com.Modelo.TipoDestino;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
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
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Ariana
 */
public class Editar_SalidaController implements Initializable {
    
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
    private TextField txt_precio;
    
    @FXML
    private ComboBox<String> cbox_estado;
    private int estado;
    
    @FXML
    private Button btn_cancelar;
    @FXML
    private Button btn_actualizar;
    
    // Variables para almacenar los datos del registro a editar
    private SalidaDetallada salidaAEditar;
    private FXMLSalidaController controladorPrincipal;
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        /**
        cargarComboBoxProductos();
        cargarComboBoxEstado();
        cargarComboBoxDestino();
        
        // Validaciones para campos numéricos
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
        * */
    }
    
    /**
     * Método para inicializar los datos del registro a editar
     
    public void inicializarDatos(SalidaDetallada salida, FXMLSalidaController controlador) {
        this.salidaAEditar = salida;
        this.controladorPrincipal = controlador;
        
        // Cargar los datos en los campos
        cargarDatosEnCampos();
    }
    
    private void cargarDatosEnCampos() {
        if (salidaAEditar != null) {
            // Seleccionar el destino correspondiente por ID
            id_destino = salidaAEditar.getIdDestino();
            for (TipoDestino destino : cbox_destino.getItems()) {
                if (destino.getIdDestino() == salidaAEditar.getIdDestino()) {
                    cbox_destino.getSelectionModel().select(destino);
                    break;
                }
            }
            
            // Seleccionar el producto correspondiente por ID
            id_producto = salidaAEditar.getIdProducto();
            for (Producto producto : cbox_producto.getItems()) {
                if (producto.getIdProducto() == salidaAEditar.getIdProducto()) {
                    cbox_producto.getSelectionModel().select(producto);
                    break;
                }
            }
            
            // Cargar cantidad y precio
            txt_cantidad.setText(String.valueOf(salidaAEditar.getCantidad()));
            txt_precio.setText(String.valueOf(salidaAEditar.getPrecio()));
            
            // Seleccionar estado basado en el estado actual
            estado = salidaAEditar.getEstado();
            String estadoTexto = (estado == 1) ? "Activo" : "Inactivo";
            cbox_estado.getSelectionModel().select(estadoTexto);
        }
    }
    
    @FXML
    private void acc_cbox_destino(ActionEvent event) {
        try {
            TipoDestino destinoSeleccionado = cbox_destino.getSelectionModel().getSelectedItem();
            if (destinoSeleccionado != null) {
                id_destino = destinoSeleccionado.getIdDestino();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void acc_cbox_producto(ActionEvent event) {
        try {
            Producto productoSeleccionado = cbox_producto.getSelectionModel().getSelectedItem();
            if (productoSeleccionado != null) {
                id_producto = productoSeleccionado.getIdProducto();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void acc_txt_cantidad(ActionEvent event) {
        // Implementar si necesitas validación adicional
    }
    
    @FXML
    private void acc_txt_precio(ActionEvent event) {
        // Implementar si necesitas validación adicional
    }
    
    @FXML
    private void acc_cbox_estado(ActionEvent event) {
        String estadoSeleccionado = cbox_estado.getSelectionModel().getSelectedItem();
        estado = "Activo".equals(estadoSeleccionado) ? 1 : 0;
    }
    
    @FXML
    private void acc_btn_cancelar(ActionEvent event) {
        // Cerrar la ventana modal
        Stage stage = (Stage) btn_cancelar.getScene().getWindow();
        stage.close();
    }
    
    @FXML
    private void acc_btn_actualizar(ActionEvent event) {
        // 1. Validar campos
        if (!validarCampos()) {
            return;
        }
        
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                conn.setAutoCommit(false);
                
                try {
                    // 2. Actualizar la tabla Salida
                    Salida salida = new Salida();
                    salida.setIdSalida(salidaAEditar.getIdSalida());
                    salida.setIdDestino(id_destino);
                    salida.setIdUsuario(salidaAEditar.getIdUsuario()); // Ahora disponible
                    salida.setFecha(salidaAEditar.getFecha()); // Mantener la fecha original
                    
                    // Actualizar la salida
                    salida.update(conn);
                    
                    // 3. Actualizar el DetalleSalida
                    DetalleSalida detalle = new DetalleSalida();
                    detalle.setIdDetalle(salidaAEditar.getIdDetalle());
                    detalle.setIdSalida(salidaAEditar.getIdSalida());
                    detalle.setIdProd(id_producto);
                    detalle.setCant(Integer.parseInt(txt_cantidad.getText().trim()));
                    detalle.setPrecio(Double.parseDouble(txt_precio.getText().trim()));
                    detalle.setEstado(estado);
                    
                    // Actualizar el detalle
                    detalle.update(conn);
                    
                    conn.commit();
                    
                    // 4. Mostrar mensaje de éxito
                    mostrarAlerta("Éxito", "Salida actualizada correctamente", Alert.AlertType.INFORMATION);
                    
                    // 5. Actualizar la tabla en el controlador principal
                    if (controladorPrincipal != null) {
                        controladorPrincipal.recargarTablaConReajuste();
                    }
                    
                    // 6. Cerrar la ventana modal
                    Stage stage = (Stage) btn_actualizar.getScene().getWindow();
                    stage.close();
                    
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
            mostrarAlerta("Error", "Por favor, ingrese valores numéricos válidos", Alert.AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error de base de datos: " + e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error inesperado: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    // Métodos auxiliares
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
        }
        
        try {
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
        }
        
        try {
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
    
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    } 
     */
}