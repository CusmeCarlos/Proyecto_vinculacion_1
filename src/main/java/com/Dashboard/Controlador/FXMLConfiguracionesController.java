/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Asistente.Asistente;
import com.gluonhq.charm.glisten.mvc.View;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import org.json.JSONObject;

/**
 * FXML Controller class
 *
 * @author ASUS
 */
public class FXMLConfiguracionesController implements Initializable {

    @FXML
    private View primary;
    @FXML
    private Button btn_editarUsuario;
    @FXML
    private Button btn_cerrarSesion;
    @FXML
    private Button btn_ActivarModoOscuro;
    @FXML
    private MenuButton btn_temaDeLaApp;
    @FXML
    private MenuItem item_tema1;
    @FXML
    private MenuItem item_tema2;
    @FXML
    private Button btn_Talkback;
    @FXML
    private MenuButton btn_TamanoTexto;
    @FXML
    private MenuItem item_textopequeno;
    @FXML
    private MenuItem item_textomediano;
    @FXML
    private MenuItem item_textogrande;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    
        this.actualizarInterfazBoton(this.leerEstadoAsistente());
    }    

    @FXML
    private void acc_btn_editarUsuario(ActionEvent event) {
    }

    @FXML
    private void acc_btn_cerrarSesion(ActionEvent event) {
    }

    @FXML
    private void acc_btn_ActivarModoOscuro(ActionEvent event) {
    }

    @FXML
    private void acc_btn_temaDeLaApp(ActionEvent event) {
    }

    @FXML
    private void acc_btn_Talkback(ActionEvent event) {
          try {
        // Leer el estado actual
        String estadoActual = leerEstadoAsistente();
        
        // Alternar el estado
        String nuevoEstado = "activo".equalsIgnoreCase(estadoActual) ? "inactivo" : "activo";
        
        // Guardar el nuevo estado
        if (guardarEstadoAsistente(nuevoEstado)) {
            // Actualizar la interfaz del botón
            actualizarInterfazBoton(nuevoEstado);
            
            // Aplicar el cambio inmediatamente
            aplicarCambioAsistente(nuevoEstado);
            
            System.out.println("Estado del asistente cambiado a: " + nuevoEstado);
        } else {
            System.err.println("Error al guardar el nuevo estado del asistente");
        }
        
    } catch (Exception e) {
        Logger.getLogger(getClass().getName()).log(Level.SEVERE, 
            "Error al cambiar estado del asistente", e);
    }
    }

    @FXML
    private void acc_btn_TamanoTexto(ActionEvent event) {
    }
    
/**
 * Lee el estado actual del asistente desde el JSON
 * @return "activo", "inactivo", o "inactivo" por defecto si hay error
 */
private String leerEstadoAsistente() {
    try {
        // Cargar el archivo JSON desde resources
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("Asistente/activacion.json");
        
        if (inputStream == null) {
            System.err.println("No se encontró el archivo Asistente/activacion.json, creando archivo por defecto");
            return "inactivo"; // Estado por defecto
        }
        
        // Leer el contenido del archivo JSON usando Scanner
        Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name());
        String content = scanner.useDelimiter("\\A").next();
        scanner.close();
        
        // Parsear el contenido JSON
        JSONObject jsonObject = new JSONObject(content);
        
        // Obtener el valor del campo "asistente"
        return jsonObject.getString("asistente");
        
    } catch (Exception e) {
        Logger.getLogger(getClass().getName()).log(Level.WARNING, 
            "Error al leer estado del asistente, usando valor por defecto", e);
        return "inactivo"; // Estado por defecto en caso de error
    }
}

/**
 * Guarda el nuevo estado del asistente en el archivo JSON
 * @param nuevoEstado "activo" o "inactivo"
 * @return true si se guardó correctamente, false en caso contrario
 */
private boolean guardarEstadoAsistente(String nuevoEstado) {
    try {
        // Crear el objeto JSON con el nuevo estado
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("asistente", nuevoEstado);
        
        // Obtener la ruta del archivo en el directorio de resources
        URL resourceUrl = getClass().getClassLoader().getResource("Asistente/activacion.json");
        String rutaArchivo;
        
        if (resourceUrl != null) {
            // Si el archivo existe, usar su ubicación
            rutaArchivo = resourceUrl.getPath();
        } else {
            // Si no existe, crear la ruta en el directorio de resources
            String userDir = System.getProperty("user.dir");
            rutaArchivo = userDir + "/src/main/resources/Asistente/activacion.json";
            
            // Crear el directorio si no existe
            File directorio = new File(userDir + "/src/main/resources/Asistente");
            if (!directorio.exists()) {
                directorio.mkdirs();
            }
        }
        
        // Escribir el JSON al archivo
        try (FileWriter fileWriter = new FileWriter(rutaArchivo)) {
            fileWriter.write(jsonObject.toString(2)); // Formato con indentación
            fileWriter.flush();
        }
        
        return true;
        
    } catch (Exception e) {
        Logger.getLogger(getClass().getName()).log(Level.SEVERE, 
            "Error al guardar estado del asistente", e);
        return false;
    }
}

/**
 * Actualiza la apariencia del botón según el estado
 * @param estado "activo" o "inactivo"
 */
private void actualizarInterfazBoton(String estado) {
    if (btn_Talkback != null) {
        if ("activo".equalsIgnoreCase(estado)) {
           btn_Talkback.setText("Asistente: ON");
            //btn_Talkback.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"); // Verde
        } else {
            btn_Talkback.setText("Asistente: OFF");
           // btn_Talkback.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;"); // Rojo
        }
    }
}

/**
 * Aplica el cambio de estado inmediatamente (iniciar o detener asistente)
 * @param estado "activo" o "inactivo"
 */
private void aplicarCambioAsistente(String estado) {
    try {
        if ("activo".equalsIgnoreCase(estado)) {
            // Iniciar el asistente si no está corriendo
            if (asistenteInstance == null || !asistenteInstance.esAsistenteActivo()) {
                asistenteInstance = new Asistente();
                asistenteInstance.iniciar();
            }
        } else {
            // Detener el asistente si está corriendo
            if (asistenteInstance != null && asistenteInstance.esAsistenteActivo()) {
               //asistenteInstance.detener(); // Asumiendo que tienes este método
                asistenteInstance = null;
            }
        }
    } catch (Exception e) {
        Logger.getLogger(getClass().getName()).log(Level.SEVERE, 
            "Error al aplicar cambio del asistente", e);
    }
}
private Asistente asistenteInstance;

/**
 * Método para inicializar el estado del botón al cargar la interfaz
 * Llamar desde initialize() o donde sea apropiado
 */
public void inicializarEstadoBoton() {
    String estadoActual = leerEstadoAsistente();
    actualizarInterfazBoton(estadoActual);
}
}
