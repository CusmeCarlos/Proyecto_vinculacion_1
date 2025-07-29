package com.Asistente;
import com.Modelo.Producto;
import org.json.JSONArray;
import java.util.Scanner;

public class Asistente {
    private Dialogo dialogo;
    private Voz voz;
    private Texto texto;
    private String estadoActual;
    private Producto productoActual;
    private Scanner scanner;
    private boolean reconocimientoVozDisponible;
    
    public Asistente() throws Exception {
        dialogo = new Dialogo("dialogo.json");
        voz = new Voz();
        texto = new Texto();
        estadoActual = "inicio";
        scanner = new Scanner(System.in);
        
        // Verificar si el reconocimiento de voz está disponible
        reconocimientoVozDisponible = texto.estaInicializado();
        
        if (!reconocimientoVozDisponible) {
            System.out.println("⚠️ El reconocimiento de voz no está disponible. Se usará entrada de texto manual.");
        } else {
            System.out.println("✅ Reconocimiento de voz inicializado correctamente.");
        }
    }
    
    // Método auxiliar para obtener entrada del usuario con validación
    private String obtenerEntradaUsuario() {
        if (reconocimientoVozDisponible) {
            try {
                System.out.println("Puedes hablar o escribir tu respuesta...");
                String entrada = texto.escucharFrase();
                
                // Si el reconocimiento de voz devuelve algo válido, usarlo
                if (entrada != null && !entrada.trim().isEmpty()) {
                    return entrada.trim();
                }
                
                // Si no funciona el reconocimiento, usar entrada manual
                System.out.print("(No se detectó voz, escribe tu respuesta): ");
                entrada = scanner.nextLine();
                return entrada.trim();
                
            } catch (Exception e) {
                System.err.println("Error en reconocimiento de voz: " + e.getMessage());
                System.out.print("(Error en reconocimiento de voz, escribe tu respuesta): ");
                return scanner.nextLine().trim();
            }
        } else {
            // Solo entrada manual
            System.out.print("Escribe tu respuesta: ");
            return scanner.nextLine().trim();
        }
    }
    
    // Método auxiliar para obtener un número entero con validación
    private int obtenerNumeroEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = obtenerEntradaUsuario();
                if (entrada.isEmpty()) {
                    System.out.println("Por favor, ingresa un número válido.");
                    continue;
                }
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido. Intenta de nuevo.");
            }
        }
    }
    
    // Método auxiliar para obtener un número decimal con validación
    private double obtenerNumeroDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = obtenerEntradaUsuario();
                if (entrada.isEmpty()) {
                    System.out.println("Por favor, ingresa un número válido.");
                    continue;
                }
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar un número válido. Intenta de nuevo.");
            }
        }
    }
    
    public void iniciar() throws Exception {
        try {
            while (!estadoActual.equals("fin")) {
                // Mostrar mensaje
                String mensaje = dialogo.obtenerMensaje(estadoActual);
                System.out.println("\n" + mensaje); // También mostrar en consola
                
                try {
                    voz.speak(mensaje);
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                
                if (dialogo.tieneOpciones(estadoActual)) {
                    // Si hay opciones, mostrar opciones al usuario
                    JSONArray opciones = dialogo.obtenerOpciones(estadoActual);
                    for (int i = 0; i < opciones.length(); i++) {
                        System.out.println((i + 1) + ". " + opciones.getJSONObject(i).getString("texto"));
                    }
                    
                    // Obtener opción con validación
                    int maxOpciones = opciones.length();
                    int opcionSeleccionada;
                    
                    while (true) {
                        try {
                            System.out.print("Elige una opción (1-" + maxOpciones + "): ");
                            String entrada = obtenerEntradaUsuario();
                            
                            if (entrada.isEmpty()) {
                                System.out.println("Por favor, selecciona una opción válida.");
                                continue;
                            }
                            
                            opcionSeleccionada = Integer.parseInt(entrada);
                            
                            if (opcionSeleccionada < 1 || opcionSeleccionada > maxOpciones) {
                                System.out.println("Opción fuera de rango. Selecciona entre 1 y " + maxOpciones);
                                continue;
                            }
                            
                            break; // Opción válida seleccionada
                            
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Debes ingresar un número válido.");
                        }
                    }
                    
                    // Cambiar estado según la opción seleccionada
                    estadoActual = dialogo.obtenerSiguienteEstado(estadoActual, opcionSeleccionada - 1);
                    
                } else {
                    // Si no hay opciones, realizar acciones relacionadas con el estado
                    switch (estadoActual) {
                        case "agregarProducto":
                            System.out.print("Escribe el nombre del producto: ");
                            String nombreProducto = obtenerEntradaUsuario();
                            if (nombreProducto.isEmpty()) {
                                System.out.println("El nombre del producto no puede estar vacío.");
                                continue;
                            }
                            productoActual = new Producto(0, 0, 1, nombreProducto, 0.0, 0.0, 0.0, 0.0, 0);
                            estadoActual = "productoNombre";
                            break;
                            
                        case "productoNombre":
                            double precio = obtenerNumeroDecimal("Escribe el precio del producto: ");
                            productoActual.setPrecio(precio);
                            estadoActual = "productoPrecio";
                            break;
                            
                        case "productoPrecio":
                            int cantidad = obtenerNumeroEntero("Escribe la cantidad del producto: ");
                            productoActual.setStock(cantidad);
                            estadoActual = "productoAgregado";
                            break;
                            
                        case "productoAgregado":
                            System.out.println("Producto agregado exitosamente");
                            estadoActual = "inicio";
                            break;
                            
                        default:
                            estadoActual = "fin";
                            break;
                    }
                }
            }
            
            // Mensaje final
            String mensajeFinal = dialogo.obtenerMensaje(estadoActual);
            System.out.println("\n" + mensajeFinal);
            try {
                voz.speak(mensajeFinal);
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz final: " + e.getMessage());
            }
            
        } finally {
            // Limpiar recursos
            cerrarRecursos();
        }
    }
    
    // Método para cerrar todos los recursos
    private void cerrarRecursos() {
        try {
            if (scanner != null) {
                scanner.close();
            }
            if (texto != null) {
                texto.cerrar();
            }
            System.out.println("✅ Recursos cerrados correctamente.");
        } catch (Exception e) {
            System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }
}