/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Asistente;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.TargetDataLine;
import org.json.JSONObject;
import org.vosk.LibVosk;
import org.vosk.Model;
import org.vosk.Recognizer;

/**
 *
 * @author e_d_d
 */
public class Texto {
    
    private Model model;
    private Recognizer recognizer;
    private TargetDataLine microphone;

    public boolean inicializarModelo() {
        try {
            LibVosk.setLogLevel(org.vosk.LogLevel.WARNINGS);

            URL resourceUrl = getClass().getClassLoader().getResource("model");
            if (resourceUrl == null) {
                System.err.println("❌ No se encontró la carpeta 'model'.");
                return false;
            }

            File modelDir = new File(resourceUrl.toURI());
            model = new Model(modelDir.getAbsolutePath());
            recognizer = new Recognizer(model, 16000);

            return true;
        } catch (Exception e) {
            System.err.println("💥 Error al inicializar modelo: " + e.getMessage());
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
            microphone.start();

            return true;
        } catch (Exception e) {
            System.err.println("💥 Error al iniciar micrófono: " + e.getMessage());
            return false;
        }
    }

    public String escucharFrase() {
        try (InputStream audioStream = new AudioInputStream(microphone)) {
            byte[] buffer = new byte[4096];

            while (true) {
                int bytesRead = audioStream.read(buffer);
                if (bytesRead < 0) break;

                if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                    String resultado = recognizer.getResult();
                    return extraerTexto(resultado);
                }
            }
        } catch (Exception e) {
            System.err.println("💥 Error al escuchar: " + e.getMessage());
        }
        return "";
    }

    public void detenerMicrofono() {
        if (microphone != null && microphone.isOpen()) {
            microphone.stop();
        }
    }

    public void reanudarMicrofono() {
        if (microphone != null && !microphone.isRunning()) {
            microphone.start();
        }
    }

    private String extraerTexto(String resultado) {
        try {
            JSONObject json = new JSONObject(resultado);
            return json.optString("text", "").trim();
        } catch (Exception e) {
            System.err.println("⚠️ Error al interpretar texto: " + e.getMessage());
            return "";
        }
    }
}
