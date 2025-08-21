package com.mindala;

import com.Asistente.Asistente;
import com.Database.Servicio_Conexion;
import com.mindala.controller_general.AppViewManager;
import com.gluonhq.charm.glisten.application.AppManager;
import com.gluonhq.charm.glisten.visual.Swatch;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MIndala extends Application {

    private final AppManager appManager = AppManager.initialize(this::postInit);

    @Override
    public void init() {
        AppViewManager.registerViewsAndDrawer();
        AppManager.getInstance().switchView("Login");
        
        Connection conn = Servicio_Conexion.conectar();
        
        if (conn != null) {
            System.out.println("✅ Conexión exitosa a la base de datos.");

            try (Statement stmt = conn.createStatement()) {
                // Puedes cambiar esto por cualquier consulta válida según tu base
                String sql = "SELECT name FROM sqlite_master WHERE type='table';";
                ResultSet rs = stmt.executeQuery(sql);

                System.out.println("📋 Tablas encontradas en la base de datos:");
                while (rs.next()) {
                    System.out.println(" - " + rs.getString("name"));
                }

                conn.close();
            } catch (Exception e) {
                System.err.println("❌ Error al ejecutar la consulta: " + e.getMessage());
            }

        } else {
            System.err.println("❌ La conexión falló.");
        }
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/Dashboard/Controlador/Login1.fxml"));
        Scene loginScene = new Scene(loader.load());
        primaryStage.setTitle("Gestor de inventario");
        primaryStage.setScene(loginScene);
        primaryStage.show();

    }

    private void postInit(Scene scene) {
        Swatch.RED.assignTo(scene);

        scene.getStylesheets().add(MIndala.class.getResource("style.css").toExternalForm());
        ((Stage) scene.getWindow()).getIcons().add(new Image(MIndala.class.getResourceAsStream("/icon.png")));
    }

    public static void main(String args[]) {
        
        launch(args);
    }
}
