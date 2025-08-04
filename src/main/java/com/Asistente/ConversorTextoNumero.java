package com.Asistente;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class ConversorTextoNumero {
    
    // Mapas para conversión de texto a número
    private static final Map<String, Integer> NUMEROS_BASICOS = new HashMap<>();
    private static final Map<String, Integer> DECENAS = new HashMap<>();
    private static final Map<String, Integer> CENTENAS = new HashMap<>();
    private static final Map<String, Long> MILES = new HashMap<>();
    
    static {
        // Números básicos (0-29)
        NUMEROS_BASICOS.put("cero", 0);
        NUMEROS_BASICOS.put("uno", 1);
        NUMEROS_BASICOS.put("una", 1);
        NUMEROS_BASICOS.put("dos", 2);
        NUMEROS_BASICOS.put("tres", 3);
        NUMEROS_BASICOS.put("cuatro", 4);
        NUMEROS_BASICOS.put("cinco", 5);
        NUMEROS_BASICOS.put("seis", 6);
        NUMEROS_BASICOS.put("siete", 7);
        NUMEROS_BASICOS.put("ocho", 8);
        NUMEROS_BASICOS.put("nueve", 9);
        NUMEROS_BASICOS.put("diez", 10);
        NUMEROS_BASICOS.put("once", 11);
        NUMEROS_BASICOS.put("doce", 12);
        NUMEROS_BASICOS.put("trece", 13);
        NUMEROS_BASICOS.put("catorce", 14);
        NUMEROS_BASICOS.put("quince", 15);
        NUMEROS_BASICOS.put("dieciséis", 16);
        NUMEROS_BASICOS.put("dieciseis", 16);
        NUMEROS_BASICOS.put("diecisiete", 17);
        NUMEROS_BASICOS.put("dieciocho", 18);
        NUMEROS_BASICOS.put("diecinueve", 19);
        NUMEROS_BASICOS.put("veinte", 20);
        NUMEROS_BASICOS.put("veintiuno", 21);
        NUMEROS_BASICOS.put("veintidós", 22);
        NUMEROS_BASICOS.put("veintidos", 22);
        NUMEROS_BASICOS.put("veintitrés", 23);
        NUMEROS_BASICOS.put("veintitres", 23);
        NUMEROS_BASICOS.put("veinticuatro", 24);
        NUMEROS_BASICOS.put("veinticinco", 25);
        NUMEROS_BASICOS.put("veintiséis", 26);
        NUMEROS_BASICOS.put("veintiseis", 26);
        NUMEROS_BASICOS.put("veintisiete", 27);
        NUMEROS_BASICOS.put("veintiocho", 28);
        NUMEROS_BASICOS.put("veintinueve", 29);
        
        // Decenas
        DECENAS.put("treinta", 30);
        DECENAS.put("cuarenta", 40);
        DECENAS.put("cincuenta", 50);
        DECENAS.put("sesenta", 60);
        DECENAS.put("setenta", 70);
        DECENAS.put("ochenta", 80);
        DECENAS.put("noventa", 90);
        
        // Centenas
        CENTENAS.put("ciento", 100);
        CENTENAS.put("cien", 100);
        CENTENAS.put("doscientos", 200);
        CENTENAS.put("doscientas", 200);
        CENTENAS.put("trescientos", 300);
        CENTENAS.put("trescientas", 300);
        CENTENAS.put("cuatrocientos", 400);
        CENTENAS.put("cuatrocientas", 400);
        CENTENAS.put("quinientos", 500);
        CENTENAS.put("quinientas", 500);
        CENTENAS.put("seiscientos", 600);
        CENTENAS.put("seiscientas", 600);
        CENTENAS.put("setecientos", 700);
        CENTENAS.put("setecientas", 700);
        CENTENAS.put("ochocientos", 800);
        CENTENAS.put("ochocientas", 800);
        CENTENAS.put("novecientos", 900);
        CENTENAS.put("novecientas", 900);
        
        // Miles y mayores
        MILES.put("mil", 1000L);
        MILES.put("millón", 1000000L);
        MILES.put("millon", 1000000L);
        MILES.put("millones", 1000000L);
        MILES.put("millardo", 1000000000L);
        MILES.put("billón", 1000000000000L);
        MILES.put("billon", 1000000000000L);
    }
    
    /**
     * Convierte texto en español a número
     * @param texto El texto a convertir (ej: "doce", "veinticinco", "ciento cincuenta")
     * @return El número correspondiente
     * @throws NumberFormatException Si no se puede convertir el texto
     */
    public static double convertirTextoANumero(String texto) throws NumberFormatException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NumberFormatException("Texto vacío o nulo");
        }
        
        // Limpiar y preparar el texto
        String textoLimpio = limpiarTexto(texto);
        
        // Si ya es un número, devolverlo directamente
        if (esNumerico(textoLimpio)) {
            return Double.parseDouble(textoLimpio);
        }
        
        try {
            return procesarTextoCompleto(textoLimpio);
        } catch (Exception e) {
            throw new NumberFormatException("No se puede convertir '" + texto + "' a número: " + e.getMessage());
        }
    }
    
    /**
     * Convierte texto a número entero
     */
    public static int convertirTextoAEntero(String texto) throws NumberFormatException {
        double resultado = convertirTextoANumero(texto);
        if (resultado != (int) resultado) {
            throw new NumberFormatException("El resultado no es un número entero: " + resultado);
        }
        return (int) resultado;
    }
    
    private static String limpiarTexto(String texto) {
        return texto.toLowerCase()
                   .trim()
                   .replaceAll("\\s+", " ")
                   .replace("á", "a")
                   .replace("é", "e")
                   .replace("í", "i")
                   .replace("ó", "o")
                   .replace("ú", "u")
                   .replace("ñ", "n");
    }
    
    private static boolean esNumerico(String texto) {
        return Pattern.matches("-?\\d+(\\.\\d+)?", texto);
    }
    
    private static double procesarTextoCompleto(String texto) {
        // Manejar casos especiales
        if (texto.equals("cero")) return 0;
        
        // Dividir por "y" para casos como "treinta y cinco"
        String[] partes = texto.split(" y ");
        if (partes.length == 2) {
            return procesarParteSimple(partes[0]) + procesarParteSimple(partes[1]);
        }
        
        // Procesar como una sola parte
        return procesarParteCompleja(texto);
    }
    
    private static double procesarParteCompleja(String texto) {
        String[] palabras = texto.split("\\s+");
        double resultado = 0;
        double numeroActual = 0;
        
        for (String palabra : palabras) {
            if (NUMEROS_BASICOS.containsKey(palabra)) {
                numeroActual += NUMEROS_BASICOS.get(palabra);
            } else if (DECENAS.containsKey(palabra)) {
                numeroActual += DECENAS.get(palabra);
            } else if (CENTENAS.containsKey(palabra)) {
                if (palabra.equals("cien") && palabras.length > 1) {
                    numeroActual += 100;
                } else {
                    numeroActual += CENTENAS.get(palabra);
                }
            } else if (MILES.containsKey(palabra)) {
                long multiplicador = MILES.get(palabra);
                if (numeroActual == 0) numeroActual = 1; // Para casos como "mil" sin número antes
                
                if (multiplicador >= 1000000) {
                    resultado += numeroActual * multiplicador;
                    numeroActual = 0;
                } else {
                    numeroActual *= multiplicador;
                }
            }
        }
        
        return resultado + numeroActual;
    }
    
    private static double procesarParteSimple(String parte) {
        parte = parte.trim();
        
        if (NUMEROS_BASICOS.containsKey(parte)) {
            return NUMEROS_BASICOS.get(parte);
        } else if (DECENAS.containsKey(parte)) {
            return DECENAS.get(parte);
        } else if (CENTENAS.containsKey(parte)) {
            return CENTENAS.get(parte);
            }
        
        // Si no se encuentra, intentar procesamiento complejo
        return procesarParteCompleja(parte);
    }
   
}