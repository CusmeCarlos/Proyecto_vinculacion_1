/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.Dashboard.Controlador;

import com.Asistente.Asistente;
import com.gluonhq.charm.glisten.control.BottomNavigationButton;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author DarkosLaptop
 */
public class Interfaz_baseController implements Initializable {
    
    // --- SINGLETON ---
    private static Interfaz_baseController instance;

    public Interfaz_baseController() {
        instance = this; // Guardamos la referencia cuando se crea la instancia
    }

    public static Interfaz_baseController getInstance() {
        return instance;
    }
        
    @FXML
    private Label label_nombrepagina;
    @FXML
    private Button btn_usuario;
    @FXML
    private Button btn_ajustes;
    @FXML
    private BottomNavigationButton btn_salidas;
    @FXML
    private BottomNavigationButton btn_entradas;
    @FXML
    private BottomNavigationButton btn_inicio;
    @FXML
    private BottomNavigationButton btn_productos;
    @FXML
    private BottomNavigationButton btn_locales;
    @FXML
    private VBox dynamicCenter;
    

    /**
     * Initializes the controller class. 
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            // Cargar la vista de Pagina_inicio.fxml al inicio
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Pagina_Inicio.fxml"));
            Parent nuevaPagina = loader.load();
 
            // Cambiar el contenido de dynamicCenter por la nueva página
         
            dynamicCenter.getChildren().setAll(nuevaPagina);
           
        //        Asistente asistente = new Asistente();
         //   asistente.iniciar();
       
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            Logger.getLogger(Interfaz_baseController.class.getName()).log(Level.SEVERE, null, ex);
        }    
       
        try {
            Asistente asistente = new Asistente();
               asistente.iniciar();
        } catch (Exception ex) {
            Logger.getLogger(Interfaz_baseController.class.getName()).log(Level.SEVERE, null, ex);
        }
       
    } 

    @FXML
    private void acc_btn_inicio(ActionEvent event) { 
        try {
            // Cargar la nueva vista de Pagina_inicio.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Pagina_Inicio.fxml"));
            // Cargar el nodo raíz de Pagina_inicio
            Parent nuevaPagina = loader.load();
        
            // Obtener el contenedor del CENTER en tu interfaz base
            // Asegúrate de que este sea el contenedor donde se debe cargar la nueva página
            VBox dynamicCenter = (VBox) btn_inicio.getScene().lookup("#dynamicCenter");
            // Cambiar el contenido del CENTER dinámicamente
            dynamicCenter.getChildren().setAll(nuevaPagina);
            
            // Cambiar el texto el titulo
            label_nombrepagina.setText("Inicio");


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_btn_usuario(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Usuarios.fxml"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Usuarios");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_btn_ajustes(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLConfiguraciones.fxml"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Ajustes");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_btn_salidas(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLSalida.fxml"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Salidas");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_btn_entradas(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/FXMLEntrdda.fxml"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Entradas");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void acc_btn_productos(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Productos.fxmL"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Productos");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void acc_btn_locales(ActionEvent event) {
        try {
            // Cargar la nueva vista de Productos.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Locales.fxml"));
            Parent nuevaPagina = loader.load();

            // Verifica si dynamicCenter es nulo
            if (dynamicCenter != null) {
                // Cambiar el contenido del CENTER dinámicamente
                dynamicCenter.getChildren().setAll(nuevaPagina);
                // Cambiar el texto el titulo
                label_nombrepagina.setText("Locales");
            } else {
                System.out.println("dynamicCenter es nulo");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void cargarPaginaEnDynamicCenter(Parent nuevaPagina, String titulo) {
        dynamicCenter.getChildren().setAll(nuevaPagina);
        label_nombrepagina.setText(titulo);
    }    
    
}
