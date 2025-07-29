package com.Asistente;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Clase que gestiona el flujo de diálogos utilizando un archivo JSON.
 * El archivo JSON define los mensajes y opciones en cada estado del diálogo.
 * 
 * @author e_d_d
 */
public class Dialogo {
    
    private Map<String, JSONObject> dialogos;
    
    /**
     * Constructor que carga el archivo JSON desde el classpath.
     * @param archivoDialogos El nombre del archivo JSON con los diálogos.
     * @throws IOException Si ocurre un error al leer el archivo.
     */
    public Dialogo(String archivoDialogos) throws IOException {
        dialogos = new HashMap<>();
        
        // Cargar el archivo desde el classpath (directorio 'resources')
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("Asistente/" + archivoDialogos);
        
        // Verificar si el archivo fue encontrado
        if (inputStream == null) {
            throw new IOException("No se pudo encontrar el archivo JSON en el classpath.");
        }
        
        // Leer el contenido del archivo JSON
        Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name());
        String content = scanner.useDelimiter("\\A").next();
        scanner.close();
        
        // Parsear el contenido JSON
        JSONObject jsonDialogos = new JSONObject(content);
        
        // Cargar cada estado de los diálogos en el mapa
        for (String key : jsonDialogos.keySet()) {
            dialogos.put(key, jsonDialogos.getJSONObject(key));
        }
    }
    
    /**
     * Obtiene el mensaje asociado a un estado del diálogo.
     * @param estado El nombre del estado.
     * @return El mensaje asociado al estado.
     */
    public String obtenerMensaje(String estado) {
        return dialogos.get(estado).getString("mensaje");
    }
    
    /**
     * Obtiene las opciones disponibles para un estado del diálogo.
     * @param estado El nombre del estado.
     * @return Un array con las opciones disponibles.
     */
    public JSONArray obtenerOpciones(String estado) {
        return dialogos.get(estado).getJSONArray("opciones");
    }
    
    /**
     * Obtiene el siguiente estado después de seleccionar una opción.
     * @param estado El nombre del estado actual.
     * @param opcionesIndex El índice de la opción seleccionada.
     * @return El nombre del siguiente estado.
     */
    public String obtenerSiguienteEstado(String estado, int opcionesIndex) {
        return obtenerOpciones(estado).getJSONObject(opcionesIndex).getString("siguiente");
    }
    
    /**
     * Verifica si un estado tiene opciones disponibles.
     * @param estado El nombre del estado.
     * @return true si el estado tiene opciones, false si no.
     */
    public boolean tieneOpciones(String estado) {
        return dialogos.get(estado).has("opciones") && dialogos.get(estado).getJSONArray("opciones").length() > 0;
    }
}
