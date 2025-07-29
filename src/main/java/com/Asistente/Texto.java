package com.Asistente;
import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.LibVosk;
import javax.sound.sampled.*;
import java.io.InputStream;
import org.json.JSONObject;

public class Texto {
    private Model model;
    private Recognizer recognizer;
    private TargetDataLine microphone;
    private boolean inicializado = false;
    
    // Constructor que inicializa automáticamente
    public Texto() {
        if (!inicializarModelo()) {
            System.err.println("⚠️ Advertencia: No se pudo inicializar el modelo de voz");
        }
        if (!iniciarMicrofono()) {
            System.err.println("⚠️ Advertencia: No se pudo inicializar el micrófono");
        }
    }
    
    // Inicializar el modelo de voz para Vosk
    public boolean inicializarModelo() {
        try {
            System.out.println("sexo");
            LibVosk.setLogLevel(org.vosk.LogLevel.WARNINGS);
            model = new Model("src/main/resources/model");
            recognizer = new Recognizer(model, 16000);
            return true;
        } catch (Exception e) {
            System.err.println("Error al inicializar modelo: " + e.getMessage());
            return false;
        }
    }
    
    public boolean iniciarMicrofono() {
        try {
            AudioFormat format = new AudioFormat(16000, 16, 1, true, false);
            DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
            
            if (!AudioSystem.isLineSupported(info)) {
                System.err.println("❌ Micrófono no compatible.");
                return false;
            }
            
            microphone = (TargetDataLine) AudioSystem.getLine(info);
            microphone.open(format);
            
            if (!microphone.isOpen()) {
                System.err.println("❌ El micrófono no se ha abierto correctamente.");
                return false;
            }
            
            microphone.start();
            inicializado = true;
            return true;
        } catch (Exception e) {
            System.err.println("💥 Error al iniciar micrófono: " + e.getMessage());
            return false;
        }
    }
    
    // Verificar si todo está inicializado correctamente
    public boolean estaInicializado() {
        return inicializado && microphone != null && microphone.isOpen() && 
               model != null && recognizer != null;
    }
    
    // Escuchar una frase y procesarla
    public String escucharFrase() {
        // Verificar que todo esté inicializado
        if (!estaInicializado()) {
            System.err.println("❌ El sistema de reconocimiento de voz no está inicializado correctamente");
            return null;
        }
        
        try {
            System.out.println("🎤 Escuchando... (habla ahora)");
            
            // Usar un timeout para evitar esperas infinitas
            long startTime = System.currentTimeMillis();
            long timeout = 5000; // 5 segundos de timeout
            
            byte[] buffer = new byte[4096];
            boolean haySonido = false;
            
            while (System.currentTimeMillis() - startTime < timeout) {
                if (microphone.available() > 0) {
                    int bytesRead = microphone.read(buffer, 0, buffer.length);
                    if (bytesRead > 0) {
                        haySonido = true;
                        if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                            String resultado = recognizer.getResult();
                            String texto = extraerTexto(resultado);
                            if (!texto.isEmpty()) {
                                System.out.println("✅ Reconocido: " + texto);
                                return texto;
                            }
                        }
                    }
                }
                
                // Pequeña pausa para no saturar el CPU
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            
            // Si llegamos aquí, no se reconoció nada
            if (!haySonido) {
                System.err.println("⚠️ No se detectó sonido del micrófono");
            } else {
                System.err.println("⚠️ No se pudo reconocer el texto hablado");
            }
            
        } catch (Exception e) {
            System.err.println("💥 Error al escuchar: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null; // Devolver null en caso de error
    }
    
    // Detener el micrófono
    public void detenerMicrofono() {
        try {
            if (microphone != null && microphone.isOpen()) {
                microphone.stop();
                microphone.close();
                System.out.println("🔇 Micrófono cerrado");
            }
            inicializado = false;
        } catch (Exception e) {
            System.err.println("Error al cerrar micrófono: " + e.getMessage());
        }
    }
    
    // Extraer texto de la respuesta de Vosk
    private String extraerTexto(String resultado) {
        try {
            JSONObject json = new JSONObject(resultado);
            return json.optString("text", "").trim();
        } catch (Exception e) {
            System.err.println("Error al interpretar texto: " + e.getMessage());
            return "";
        }
    }
    
    // Método para limpiar recursos al finalizar
    public void cerrar() {
        detenerMicrofono();
        if (recognizer != null) {
            recognizer.close();
        }
        if (model != null) {
            model.close();
        }
    }
}