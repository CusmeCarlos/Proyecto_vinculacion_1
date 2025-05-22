/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import com.gluonhq.charm.down.Services;
import com.gluonhq.charm.down.plugins.StorageService;
import java.nio.file.Path;
import java.io.File;
import java.util.Optional;
import com.gluonhq.charm.down.Services;
import com.gluonhq.charm.down.plugins.StorageService;
/**
 *
 * @author e_d_d
 */
public class Servicio_Conexion {
    

    private static final String DB_NAME = "mindala.db";

    public static Connection conectar() {
        try {
            // Copiar base si no existe
            copyDatabaseIfNeeded();

            // Obtener path a DB
            String dbPath = getDatabasePath();

            // Conectar SQLite
            String url = "jdbc:sqlite:" + dbPath;
            return DriverManager.getConnection(url);

        } catch (Exception e) {
            System.err.println("❌ Error conectando SQLite: " + e.getMessage());
            return null;
        }
    }

    private static void copyDatabaseIfNeeded() throws IOException {
        File dbFile = new File(getDatabasePath());
        if (!dbFile.exists()) {
            // Crear directorios padre si no existen
            dbFile.getParentFile().mkdirs();

            // Abrir recurso empaquetado
            try (InputStream is = Servicio_Conexion.class.getResourceAsStream("/db/" + DB_NAME)) {
                if (is == null) {
                    throw new FileNotFoundException("No se encontró la base en recursos /db/" + DB_NAME);
                }
                Files.copy(is, dbFile.toPath());
                System.out.println("📁 Base copiada a: " + dbFile.getAbsolutePath());
            }
        }
    }

    private static String getDatabasePath() {
      Optional<StorageService> storage = Services.get(StorageService.class);
    if (storage.isPresent()) {
        Optional<File> privateStorageOpt = storage.get().getPrivateStorage();
        if (privateStorageOpt.isPresent()) {
            File privateStorage = privateStorageOpt.get();
            File dbFile = new File(privateStorage, DB_NAME);
            return dbFile.getAbsolutePath();
        } else {
            throw new RuntimeException("No se pudo obtener el path privado del almacenamiento");
        }
    } else {
        // fallback desktop
        String userDir = System.getProperty("user.dir");
        return userDir + File.separator + "db" + File.separator + DB_NAME;
    }
    }
}
