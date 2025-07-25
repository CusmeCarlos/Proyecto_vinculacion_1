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
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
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


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     
        cargarComboBoxProductos();
        cargarComboBoxEstado();
        cargarComboBoxDestino();
        cargarusuarioId();
        cargarinformaciondetablaSalida(idUsuario);
        
        // NUMERACIÓN INVERSA: El más reciente (arriba) tiene el número más alto
        colum_num.setCellValueFactory(cellData -> {
        int totalItems = table_Lista_de_salidas.getItems().size();
        int index = table_Lista_de_salidas.getItems().indexOf(cellData.getValue());
        int numeroMostrar = totalItems - index; // Inversión: último = mayor número
        return new javafx.beans.property.SimpleIntegerProperty(numeroMostrar).asObject();
        });
        
        colum_destino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        colum_producto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colum_cantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colum_precio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        
        // Listener para actualizar numeración cuando cambien los datos
        table_Lista_de_salidas.getItems().addListener((javafx.collections.ListChangeListener.Change<? extends SalidaDetallada> change) -> {
        table_Lista_de_salidas.refresh(); // Refrescar numeración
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
    }    

    @FXML
    private void acc_cbox_filtrar_por(ActionEvent event) {
    }

    @FXML
    private void acc_btn_eliminar(ActionEvent event) {
            SalidaDetallada salidaAEliminar = table_Lista_de_salidas.getSelectionModel().getSelectedItem();

        if (salidaAEliminar != null) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Eliminación");
        alert.setHeaderText("¿Está seguro de que desea eliminar esta salida?");
        alert.setContentText("Destino: " + salidaAEliminar.getDestino() + 
                            "\nProducto: " + salidaAEliminar.getNombreProducto() + 
                            "\nCantidad: " + salidaAEliminar.getCantidad());

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
                    if (conn != null) {
                        conn.setAutoCommit(false); // Iniciar transacción

                        try {
                            // 1. Eliminar el DetalleSalida asociado                           
                            //DetalleSalida detalle = new DetalleSalida();
                            //detalle.setIdDetalle(salidaAEliminar.getIdDetalle()); // Asume que SalidaDetallada tiene este método
                            //detalle.deactivate(conn); // O .delete(conn) si es eliminación física

                            // 2. Eliminar la Salida principal
                            Salida salida = new Salida();
                            salida.setIdSalida(salidaAEliminar.getIdSalida());
                            salida.delete(conn);

                            conn.commit(); // Confirmar transacción
                            mostrarAlerta("Éxito", "Salida eliminada correctamente.", Alert.AlertType.INFORMATION);
                            cargarinformaciondetablaSalida(idUsuario); // Recargar la tabla
                            limpiarCampos(); // Limpiar formulario y resetear estado
                        } catch (SQLException e) {
                            conn.rollback(); // Revertir transacción en caso de error
                            throw e; // Relanzar la excepción para el catch externo
                        } finally {
                            conn.setAutoCommit(true); // Restaurar auto-commit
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
        } else {
            mostrarAlerta("Advertencia", "Por favor, seleccione una salida para eliminar.", Alert.AlertType.WARNING);
        }
     
    }

    @FXML
    private void acc_btn_editar(ActionEvent event) {
        
        // 1. Obtener el elemento seleccionado
        SalidaDetallada salidaSeleccionada = table_Lista_de_salidas.getSelectionModel().getSelectedItem();
    
        if (salidaSeleccionada == null) {
            mostrarAlerta("Advertencia", "Por favor, seleccione una salida para editar.", Alert.AlertType.WARNING);
            return;
        }
        
        try {
            // 2. Cargar el FXML de la ventana de edición
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Editar_Salida.fxml"));
            Parent root = loader.load();
        
            // 3. Obtener el controlador de la ventana de edición
            Editar_SalidaController editarController = loader.getController();
        
            // 4. Pasar los datos del registro seleccionado al controlador de edición
            editarController.inicializarDatos(salidaSeleccionada, this);
        
            // 5. Crear y configurar la ventana modal
            Stage modalStage = new Stage();
            modalStage.setTitle("Editar Salida");
            modalStage.setScene(new Scene(root));
        
            // Configurar como modal
            modalStage.initModality(Modality.WINDOW_MODAL);
            modalStage.initOwner(btn_editar.getScene().getWindow());
        
            // Hacer que no se pueda redimensionar
            modalStage.setResizable(false);
        
            // 6. Mostrar la ventana modal y esperar hasta que se cierre
            modalStage.showAndWait();
        
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "No se pudo abrir la ventana de edición: " + e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error", "Error inesperado: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    // Método público para recargar la tabla desde el controlador de edición
    public void recargarTabla() {
    cargarinformaciondetablaSalida(idUsuario);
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
            // Iniciar transacción
            conn.setAutoCommit(false);
            
            try {
                // 2. Crear y guardar la Salida principal
                Salida nuevaSalida = new Salida();
                nuevaSalida.setIdDestino(id_destino);
                nuevaSalida.setIdUsuario(idUsuario);
                
                // Establecer fecha actual
                java.time.LocalDate fechaActual = java.time.LocalDate.now();
                nuevaSalida.setFecha(fechaActual.toString());
                
                // Guardar salida y obtener el ID generado
                nuevaSalida.save(conn);
                int idSalidaGenerado = nuevaSalida.getIdSalida();
                
                // 3. Crear y guardar el DetalleSalida
                DetalleSalida nuevoDetalle = new DetalleSalida();
                nuevoDetalle.setIdSalida(idSalidaGenerado);
                nuevoDetalle.setIdProd(id_producto);
                nuevoDetalle.setCant(Integer.parseInt(txt_cantidad.getText().trim()));
                nuevoDetalle.setPrecio(Double.parseDouble(txt_precio.getText().trim()));
                nuevoDetalle.setEstado(estado);
                
                // Guardar detalle
                nuevoDetalle.save(conn);
                
                // Confirmar transacción
                conn.commit();
                
                // 4. Limpiar campos después del éxito
                limpiarCampos();
                
                // 5. Recargar la tabla
                cargarinformaciondetablaSalida(idUsuario);
                
                // 6. Mostrar mensaje de éxito
                mostrarAlerta("Éxito", "Salida agregada correctamente", Alert.AlertType.INFORMATION);
                
            } catch (Exception e) {
                // Rollback en caso de error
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
    
    
    private void cargarinformaciondetablaSalida(int idUsuarioActual) {
        try (Connection conn = com.Database.Servicio_Conexion.conectar()) {
            if (conn != null) {
                List<SalidaDetallada> lista = com.Modelo.UsuariosDetallados.get20SalidasPorUsuario(conn, idUsuarioActual);
                ObservableList<SalidaDetallada> data = FXCollections.observableArrayList(lista);
                table_Lista_de_salidas.setItems(data);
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
