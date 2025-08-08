/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Asistente;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author e_d_d
 */
public class Voz {
    public static void speak(String text) throws IOException {
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println(System.getProperty("os.name"));

        try {
            if (os.contains("win")) {
                speakWindows(text);
            } else if (os.contains("mac")) {
                speakMac(text);
            } else if (os.contains("nux") || os.contains("nix")) {
                speakLinux(text);
            } else if (os.contains("android")) {
                System.err.println("En Android, usa android.speech.tts.TextToSpeech directamente.");
            } else {
                System.err.println("Sistema operativo no compatible para TTS.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Windows: usa PowerShell con System.Speech.Synthesis en español
private static void speakWindows(String text) throws IOException {
    String voiceName = "Microsoft Sabina Desktop"; // Español
    String fallbackVoice = "Microsoft Zira Desktop"; // Inglés

    String escapedText = text.replace("'", "''");

    String script = String.format("""
        powershell.exe -Command "Add-Type -AssemblyName System.Speech;
        $speak = New-Object System.Speech.Synthesis.SpeechSynthesizer;
        $voices = $speak.GetInstalledVoices().VoiceInfo;
        if ($voices.Name -contains '%s') {
            $speak.SelectVoice('%s');
        } else {
            $speak.SelectVoice('%s');
        }
        $speak.Speak('%s');"
        """, voiceName, voiceName, fallbackVoice, escapedText);

    try {
        Process p = Runtime.getRuntime().exec(script);
        p.waitFor(); // Espera a que termine el TTS
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}



    // macOS: usa el comando `say` con voz española si está disponible
    private static void speakMac(String text) throws IOException {
        // Prueba con voz 'Jorge' (español de España) o 'Monica'/'Paulina' (Latino)
        String[] voices = {"Jorge", "Monica", "Paulina"};
        for (String voice : voices) {
            if (voiceExistsMac(voice)) {
                Runtime.getRuntime().exec(new String[]{"say", "-v", voice, text});
                return;
            }
        }
        // Fallback sin especificar voz
        Runtime.getRuntime().exec(new String[]{"say", text});
    }

    private static boolean voiceExistsMac(String voice) {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"say", "-v", voice, "test"});
            return p.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    // Linux: usa `espeak` o `festival` con idioma español
    private static void speakLinux(String text) throws IOException {
        if (isCommandAvailable("espeak")) {
            Runtime.getRuntime().exec(new String[]{
                "espeak", "-v", "es", text
            });
        } else if (isCommandAvailable("festival")) {
            String cmd = "(voice_el_diphone)\n(SayText \"" + text.replace("\"", "") + "\")";
            Process p = Runtime.getRuntime().exec("festival --pipe");
            p.getOutputStream().write(cmd.getBytes());
            p.getOutputStream().flush();
            p.getOutputStream().close();
        } else {
            System.err.println("No se encontró espeak ni festival. Instálalos con: sudo apt install espeak");
        }
    }

    // Verifica si un comando está disponible en el sistema
    private static boolean isCommandAvailable(String command) {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"which", command});
            BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
            return reader.readLine() != null;
        } catch (IOException e) {
            return false;
        }
    }
}
