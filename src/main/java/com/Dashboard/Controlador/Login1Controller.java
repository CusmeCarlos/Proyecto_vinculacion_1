package com.Dashboard.Controlador;

import com.Asistente.Asistente;
import com.Database.Servicio_Conexion;
import com.Modelo.DetalleEntradaDetallado;
import com.Modelo.DetalleSalidaDetallado;
import com.Modelo.EntradaDetallada;
import com.Modelo.LocalDetallado;
import com.Modelo.ProductosDetallados;
import com.Modelo.SalidaDetallada;
import com.Modelo.Usuario;
import com.Modelo.UsuariosDetallados;
import com.gluonhq.charm.glisten.animation.BounceInRightTransition;
import com.gluonhq.charm.glisten.application.AppManager;
import com.gluonhq.charm.glisten.mvc.View;
import com.mindala.controller_general.AppViewManager;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class Login1Controller implements Initializable {

    @FXML
    private Circle circle;
    @FXML
    private Label labelA;
    @FXML
    private Label tituloApp;
    @FXML
    private ImageView img_user;
    @FXML
    private TextField user;
    @FXML
    private ImageView img_contraseña;
    @FXML
    private PasswordField contraseña;
    @FXML
    private Button btn_Ingresar;
    @FXML
    private Hyperlink link;

    private List<Usuario> listaUsuarios = new ArrayList<>();
    @FXML
    private View Login;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        Connection conn = Servicio_Conexion.conectar();
        if (conn != null) {
            try {
                listaUsuarios = Usuario.getAll(conn); 
            } catch (SQLException ex) {
                Logger.getLogger(Login1Controller.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            System.err.println("La conexión falló.");
        }
    }

    @FXML
    private void acc_btn_ingresar(ActionEvent event) {
        String usuarioIngresado = user.getText().trim();
        String contraseñaIngresada = contraseña.getText().trim();  
        boolean encontrado = false;

        for (Usuario u : listaUsuarios) {
            if (u.getUsuario().equals(usuarioIngresado) && u.getClave().equals(contraseñaIngresada)) {
                encontrado = true;

                // Convertir Usuario a UsuariosDetallados
                UsuariosDetallados usuarioDetallado = new UsuariosDetallados(u);
                UsuariosDetallados.setUsuarioSesion(usuarioDetallado); // Guardar sesión

                System.out.println("Usuario autenticado: " + usuarioDetallado.getNombres() + " " + usuarioDetallado.getApellido());
                System.out.println("Usuario en sesión: " + UsuariosDetallados.getUsuarioSesion().getIdUsuario());

                // Aquí puedes redirigir a otra vista si lo deseas
                try {
                  //  Asistente asistente = new Asistente();
                //asistente.iniciar();  // Iniciar el asistente (esto puede ser una interacción que inicie el flujo)

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Interfaz_base.fxml"));
                    Scene interfazBaseScene = new Scene(loader.load());
                    Stage stage = (Stage) btn_Ingresar.getScene().getWindow(); // Obtener la ventana actual
                    stage.setTitle("Gestor de inventario");
                    stage.setScene(interfazBaseScene); // Cargar la nueva vista
                    stage.show(); // Mostrar la nueva vista
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (Exception ex) {
                    Logger.getLogger(Login1Controller.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
            }
        }
        
        if (!encontrado) {
            System.out.println("Credenciales inválidas");
        }
    }
}
