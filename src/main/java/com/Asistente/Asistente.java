package com.Asistente;

import com.Modelo.DetalleEntrada;
import com.Modelo.DetalleSalida;
import com.Modelo.Entrada;
import com.Modelo.Producto;
import com.Modelo.Proveedor;
import com.Modelo.Salida;
import com.Modelo.TipoDeMaterial;
import com.Modelo.TipoDestino;
import com.Modelo.UsuariosDetallados;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import java.util.Scanner;
import java.util.Set;
import org.json.JSONObject;

public class Asistente {

    private Dialogo dialogo;
    private Voz voz;
    private Texto texto;
    private String estadoActual;
    private Producto productoActual;
    private Scanner scanner;
    private boolean reconocimientoVozDisponible;
    private Entrada entradaActual;
    private Salida salidaActual;
    private UsuariosDetallados UsuarioActual = UsuariosDetallados.getUsuarioSesion();
    private DetalleEntrada detalleEntradaActual;
    private DetalleSalida detalleSalidaActual;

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

    /*
    |                    |
    |----- Entradas -----|
    |                    |
     */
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
    // Método auxiliar para obtener un número entero con validación y conversión de texto

    private int obtenerNumeroEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje + " (puedes usar números o palabras como 'doce', 'veinticinco'): ");
                String entrada = obtenerEntradaUsuario();
                if (entrada.isEmpty()) {
                    System.out.println("Por favor, ingresa un número válido.");
                    continue;
                }

                // Intentar convertir usando el conversor de texto a número
                try {
                    return ConversorTextoNumero.convertirTextoAEntero(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Error: No se pudo convertir '" + entrada + "' a número. "
                            + "Puedes usar números (ej: 12) o palabras (ej: doce, veinticinco). Intenta de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }
    }

    // Método auxiliar para obtener un número decimal con validación y conversión de texto
    private double obtenerNumeroDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje + " (puedes usar números o palabras como 'doce punto cinco', 'veinticinco'): ");
                String entrada = obtenerEntradaUsuario();
                if (entrada.isEmpty()) {
                    System.out.println("Por favor, ingresa un número válido.");
                    continue;
                }

                // Manejar casos con "punto" o "coma" para decimales
                entrada = preprocesarDecimal(entrada);

                // Intentar convertir usando el conversor de texto a número
                try {
                    return ConversorTextoNumero.convertirTextoANumero(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Error: No se pudo convertir '" + entrada + "' a número. "
                            + "Puedes usar números (ej: 12.5) o palabras (ej: doce punto cinco). Intenta de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }
    }

    // Método para preprocesar entradas decimales habladas
  private String preprocesarDecimal(String entrada) {
    // Convertir "punto" y "coma" a "."
    entrada = entrada.toLowerCase()
            .replace(" punto ", ".")
            .replace(" coma ", ".")
            .replace("punto ", ".")
            .replace("coma ", ".")
            .replace(" punto", ".")
            .replace(" coma", ".");
    
    // Manejar casos como "doce punto cinco" -> intentar convertir las partes
    if (entrada.contains(".")) {
        String[] partes = entrada.split("\\.");
        System.out.println("Partes: " + Arrays.toString(partes)); // Corrección para ver el contenido
        
        if (partes.length == 2) {
            try {
                // Intentar convertir cada parte
                double parteEntera = ConversorTextoNumero.convertirTextoANumero(partes[0]);
                System.out.println("Parte entera: " + parteEntera);
                double parteDecimal = ConversorTextoNumero.convertirTextoANumero(partes[1]);
                System.out.println("Parte decimal: " + parteDecimal);
                
                // Construir el número decimal correctamente
                // La parte decimal debe ser tratada según su número de dígitos
                String resultado;
                if (parteDecimal < 10) {
                    // Un solo dígito: 5 -> 0.5
                    resultado = String.valueOf(parteEntera + parteDecimal / 10.0);
                } else if (parteDecimal < 100) {
                    // Dos dígitos: 25 -> 0.25
                    resultado = String.valueOf(parteEntera + parteDecimal / 100.0);
                } else {
                    // Más dígitos: ajustar según corresponda
                    int digitos = String.valueOf((int)parteDecimal).length();
                    resultado = String.valueOf(parteEntera + parteDecimal / Math.pow(10, digitos));
                }
                
                return resultado;
                
            } catch (NumberFormatException e) {
                // Si no se puede convertir, devolver la entrada original
                return entrada;
            }
        }
    }
    return entrada;
}
    // Método auxiliar para obtener opción de menú con conversión de texto
    private int obtenerOpcionMenu(int maxOpciones) {
        while (true) {
            try {
                System.out.print("Elige una opción (1-" + maxOpciones + ") - puedes decir el número o escribirlo: ");
                String entrada = obtenerEntradaUsuario();
                Set<String> palabrasClave = new HashSet<>();
                palabrasClave.add("pudo");
                palabrasClave.add("hubo");
                palabrasClave.add("puedo");
                palabrasClave.add("hugo");
                palabrasClave.add("puro");
                palabrasClave.add("un modo");
               if (palabrasClave.contains(entrada)) {
                    entrada = "uno";
                }
                if (entrada.isEmpty()) {
                    System.out.println("Por favor, selecciona una opción válida.");
                    continue;
                }

                int opcionSeleccionada;
                try {
                    opcionSeleccionada = ConversorTextoNumero.convertirTextoAEntero(entrada);
                } catch (NumberFormatException e) {
                    System.out.println("Error: No se pudo entender '" + entrada + "'. "
                            + "Puedes decir números como 'uno', 'dos' o escribir '1', '2', etc.");
                    continue;
                }

                if (opcionSeleccionada < 1 || opcionSeleccionada > maxOpciones) {
                    System.out.println("Opción fuera de rango. Selecciona entre 1 y " + maxOpciones);
                    continue;
                }

                return opcionSeleccionada;

            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage() + ". Intenta de nuevo.");
            }
        }
    }
public boolean esAsistenteActivo() {
    try {
        // Cargar el archivo JSON desde resources (mismo patrón que en Dialogo)
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("Asistente/activacion.json");
        
        // Verificar si el archivo fue encontrado
        if (inputStream == null) {
            System.err.println("No se encontró el archivo Asistente/activacion.json");
            return false;
        }
        
        // Leer el contenido del archivo JSON usando Scanner
        Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name());
        String content = scanner.useDelimiter("\\A").next();
        scanner.close();
        
        // Parsear el contenido JSON usando org.json.JSONObject
        JSONObject jsonObject = new JSONObject(content);
        
        // Obtener el valor del campo "asistente"
        String estadoAsistente = jsonObject.getString("asistente");
        
        // Verificar si está activo
        return "activo".equalsIgnoreCase(estadoAsistente);
        
    } catch (Exception e) {
      //  Logger.getLogger(Interfaz_baseController.class.getName()).log(Level.SEVERE, 
       //     "Error al leer configuración del asistente", e);
        return false; // Por defecto inactivo si hay error
    }
}
    /*
    |                    |
    |----- Procesos -----|
    |                    |
     */
    public void iniciar() throws Exception {
       
        try {
             if(esAsistenteActivo()){
       
            // Mostrar instrucciones iniciales
            System.out.println("\n🎯 ¡Bienvenido al Sistema de Inventario!");

            while (!estadoActual.equals("fin")) {
                // Mostrar mensaje
                String mensaje = dialogo.obtenerMensaje(estadoActual);
                System.out.println("\n" + mensaje);

                try {
                    voz.speak(mensaje);
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                if (dialogo.tieneOpciones(estadoActual)) {
                    // Si hay opciones, mostrar opciones al usuario
                    JSONArray opciones = dialogo.obtenerOpciones(estadoActual);
                    for (int i = 0; i < opciones.length(); i++) {
                        String textoOpcion = opciones.getJSONObject(i).getString("texto");
                        voz.speak((i + 1) + ". " + textoOpcion);
                        System.out.println((i + 1) + ". " + textoOpcion);
                    }

                    // Obtener opción con validación y conversión de texto
                    int maxOpciones = opciones.length();
                    int opcionSeleccionada = obtenerOpcionMenu(maxOpciones);

                    // Mostrar confirmación de la opción seleccionada
                    String textoOpcion = opciones.getJSONObject(opcionSeleccionada - 1).getString("texto");
                    voz.speak("Has seleccionado: " + opcionSeleccionada + ". " + textoOpcion);
                    System.out.println("✅ Has seleccionado: " + opcionSeleccionada + ". " + textoOpcion);

                    // Cambiar estado según la opción seleccionada
                    estadoActual = dialogo.obtenerSiguienteEstado(estadoActual, opcionSeleccionada - 1);

                } else {
                    // Si no hay opciones, realizar acciones relacionadas con el estado

                    // Verificar si es parte del proceso de creación de productos
                    if (esEstadoDeProducto(estadoActual)) {
                        procesarCreacionProducto();
                    } else if (esEstadoDeEntrada(estadoActual)) {
                        procesarCreacionEntrada();
                    } else if (esEstadoDeSalida(estadoActual)) {
                        procesarCreacionSalida();
                    } else {
                        // Manejar otros estados que no son de productos
                        switch (estadoActual) {
                            case "agregarCliente":
                                // Lógica para agregar cliente (puedes implementar similar a productos)
                                System.out.println("Funcionalidad de agregar cliente pendiente de implementar");
                                estadoActual = "decidir";
                                break;

                            case "verInventario":
                                // Lógica para ver inventario
                                System.out.println("Funcionalidad de ver inventario pendiente de implementar");
                                estadoActual = "decidir";
                                break;

                            default:
                                estadoActual = "decidir";
                                break;
                        }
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
     
        }
        } finally {
            // Limpiar recursos
            cerrarRecursos();
        }
    }

    // ----------- PRODUCTOS -----------------
    // Método separado para manejar la creación de productos
    private void crearProducto() {
        try {
            // Preguntar por voz el nombre del producto
            String mensajeVoz = "Por favor, dime el nombre del producto que deseas agregar";
            try {
                voz.speak(mensajeVoz);
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            System.out.print("Escribe el nombre del producto: ");
            String nombreProducto = obtenerEntradaUsuario();
            if (nombreProducto.isEmpty()) {
                System.out.println("El nombre del producto no puede estar vacío.");
                estadoActual = "agregarProducto";
                return;
            }
            productoActual.setNombreProducto(nombreProducto);
            System.out.println("Nombre ingresado: " + nombreProducto);

            // Confirmar por voz
            try {
                voz.speak("Has ingresado: " + nombreProducto);
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            estadoActual = "confirmarNombre";
            return;

        } catch (Exception e) {
            System.err.println("Error al crear producto: " + e.getMessage());
            estadoActual = "decidir";
        }
    }

// Método para manejar el proceso completo de creación de productos
    private void procesarCreacionProducto() throws SQLException {
        switch (estadoActual) {
            case "agregarProducto":
                // Inicializar producto
                productoActual = new Producto();
                productoActual.setEstado(1); // Estado activo por defecto
                crearProducto();
                break;

            case "productoNombre":
                // Preguntar precio por voz
                try {
                    voz.speak("Ahora necesito que me digas el precio del producto");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                double precio = obtenerNumeroDecimal("Escribe el precio del producto");
                productoActual.setPrecio(precio);
                productoActual.setPrecioInicial(precio);
                productoActual.setPrecioUnitario(precio);
                System.out.println("Precio ingresado: $" + precio);

                try {
                    voz.speak("Has ingresado el precio: " + precio + " dolares");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                estadoActual = "confirmarPrecio";
                break;

            case "productoPrecio":
                // Preguntar cantidad por voz
                try {
                    voz.speak("Ahora necesito que me digas la cantidad o stock del producto");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                int cantidad = obtenerNumeroEntero("Escribe la cantidad del producto");
                productoActual.setStock(cantidad);
                System.out.println("Cantidad ingresada: " + cantidad + " unidades");

                try {
                    voz.speak("Has ingresado la cantidad: " + cantidad + " unidades");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                estadoActual = "confirmarCantidad";
                break;

            case "productoCantidad":
                // Preguntar IVA por voz
                try {
                    voz.speak("Ahora necesito que me digas el porcentaje de IVA que aplica al producto");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                double iva = obtenerNumeroDecimal("Escribe el porcentaje de IVA (ejemplo: 15 para 15%)");
                if (iva >= 1) {
                    iva = iva / 100;  // Si es 15, se convierte a 0.15, si es 25 se convierte a 0.25, etc.
                }
                productoActual.setIva(iva);
                System.out.println("IVA ingresado: " + iva + "%");

                try {
                    voz.speak("Has ingresado el IVA: " + iva + " por ciento");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                estadoActual = "confirmarIVA";
                break;

            case "productoIVA":
                mostrarTiposDeMaterialReales();
                estadoActual = "productoTipoMaterial";
                break;

            case "productoPrecioInicial":

            case "productoTipoMaterial":
                // Guardar producto en base de datos si es necesario
                Connection conn = com.Database.Servicio_Conexion.conectar(); // Implementa este método según tu configuración
                productoActual.save(conn);

                System.out.println("\n🎉 ¡Producto creado exitosamente!");
                mostrarResumenProducto();
                estadoActual = "productoAgregado";
                break;

            default:
                estadoActual = "decidir";
                break;
        }
    }
//----------- ENTRADAS ------------------

// Método separado para manejar la creación de entradas
    private void crearEntrada() {
        try {
            // Preguntar por voz el ID del proveedor
            mostrarProveedoreslRealesEntradas();

            estadoActual = "confirmarProveedor";
            return;

        } catch (Exception e) {
            System.err.println("Error al crear entrada: " + e.getMessage());
            estadoActual = "decidir";
        }
    }

    private void procesarCreacionEntrada() throws SQLException {
        switch (estadoActual) {
            case "agregarEntrada":
                // Inicializar entrada
                entradaActual = new Entrada();
                crearEntrada();
                break;

            case "entradaProveedor":
                // Usuario responsable automático (usuario actual)
                int idUsuario = this.UsuarioActual.getIdUsuario();
                entradaActual.setIdUsuario(idUsuario);
                System.out.println("ID de usuario ingresado: " + idUsuario);
                estadoActual = "entradaUsuario";
                break;

            case "entradaUsuario":
                // Fecha automática (fecha actual)
                entradaActual.setFecha(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                System.out.println("Fecha establecida: " + entradaActual.getFecha());

                try {
                    voz.speak("Fecha establecida: " + entradaActual.getFecha());
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                estadoActual = "confirmarFechaEntrada";
                break;

            case "entradaFecha":
                // Guardar entrada en base de datos y obtener ID generado
                Connection conn = com.Database.Servicio_Conexion.conectar();
                int idEntradaGenerado = entradaActual.saveconID(conn);
                conn.close();

                System.out.println("\n🎉 ¡Entrada creada exitosamente con ID: " + idEntradaGenerado + "!");
                mostrarResumenEntrada();

                // Preguntar si desea agregar productos a la entrada
                estadoActual = "preguntarAgregarDetalles";
                break;

            case "preguntarAgregarDetalles":
                // Este caso se maneja en el switch principal del asistente
                break;

            case "agregarDetalleEntrada":
                // Inicializar detalle de entrada
                detalleEntradaActual = new DetalleEntrada();
                detalleEntradaActual.setIdEntrada(entradaActual.getIdEntrada());
                detalleEntradaActual.setEstado(1); // Estado activo por defecto

                // Solicitar ID del producto
                solicitarProductoParaDetalle();
                break;

            case "detalleProductoId":
                // Solicitar cantidad
                solicitarCantidadDetalle();
                break;

            case "detalleCantidad":
                // Solicitar precio
                solicitarPrecioDetalle();
                break;

            case "detallePrecio":
                // Solicitar IVA
                solicitarIVADetalle();
                break;

            case "detalleIVA":
                // Guardar detalle de entrada
                Connection connDetalle = com.Database.Servicio_Conexion.conectar();
                detalleEntradaActual.save(connDetalle);
                connDetalle.close();

                System.out.println("\n✅ Producto agregado a la entrada exitosamente!");
                mostrarResumenDetalleEntrada();

                estadoActual = "detalleAgregado";
                break;

            case "detalleAgregado":
                // Este caso se maneja en el switch principal del asistente
                break;

            default:
                estadoActual = "decidir";
                break;
        }
    }

// ----------- MÉTODOS AUXILIARES PARA DETALLES DE ENTRADA (COMPLETOS) -----------
    private void solicitarProductoParaDetalle() {
        try {
            mostrarProductosReales();
            estadoActual = "confirmarProductoId";
        } catch (Exception e) {
            System.err.println("Error al solicitar producto: " + e.getMessage());
            estadoActual = "agregarDetalleEntrada";
        }
    }

    private void solicitarCantidadDetalle() {
        try {
            voz.speak("Ahora necesito que me digas la cantidad del producto para esta entrada");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        int cantidad = obtenerNumeroEntero("Escribe la cantidad del producto");
        detalleEntradaActual.setCant(cantidad);
        System.out.println("Cantidad ingresada: " + cantidad + " unidades");

        try {
            voz.speak("Has ingresado la cantidad: " + cantidad + " unidades");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        estadoActual = "confirmarCantidadDetalle";
    }

    private void solicitarPrecioDetalle() {
        try {
            voz.speak("Ahora necesito que me digas el precio unitario del producto en esta entrada");
        } catch (IOException e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        double precio = obtenerNumeroDecimal("Escribe el precio unitario del producto");
        detalleEntradaActual.setPrecio(precio);
        System.out.println("Precio ingresado: $" + precio);

        try {
            voz.speak("Has ingresado el precio: " + precio + " dólares");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        estadoActual = "confirmarPrecioDetalle";
    }

    private void solicitarIVADetalle() {
        try {
            voz.speak("Ahora necesito que me digas el porcentaje de IVA para este producto");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        double iva = obtenerNumeroDecimal("Escribe el porcentaje de IVA (ejemplo: 15 para 15%)");
        if (iva >= 1) {
            iva = iva / 100;  // Si es 15, se convierte a 0.15, si es 25 se convierte a 0.25, etc.
        }
        detalleEntradaActual.setIva(iva);
        System.out.println("IVA ingresado: " + iva + "%");

        try {
            voz.speak("Has ingresado el IVA: " + iva + " por ciento");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        estadoActual = "confirmarIVADetalle";
    }

// ----------- MÉTODO PARA MOSTRAR PRODUCTOS DISPONIBLES -----------
    private void mostrarProductosReales() {
        try {
            Connection conn = com.Database.Servicio_Conexion.conectar();
            List<Producto> productos = Producto.getAll(conn);

            if (productos.isEmpty()) {
                System.out.println("No hay productos disponibles.");
                try {
                    voz.speak("No hay productos disponibles en el sistema");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                estadoActual = "entradaAgregada";
                return;
            }

            System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
            StringBuilder opcionesVoz = new StringBuilder("Selecciona el producto para agregar a la entrada. Las opciones son: ");

            for (int i = 0; i < productos.size(); i++) {
                Producto producto = productos.get(i);
                System.out.println((i + 1) + ". " + producto.getNombreProducto()
                        + " - Stock actual: " + producto.getStock()
                        + " - Precio: $" + producto.getPrecio());
                opcionesVoz.append((i + 1)).append(", ").append(producto.getNombreProducto()).append(". ");
            }

            try {
                voz.speak(opcionesVoz.toString());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            int opcionProducto = obtenerOpcionMenu(productos.size());
            Producto productoSeleccionado = productos.get(opcionProducto - 1);
            detalleEntradaActual.setIdProd(productoSeleccionado.getIdProducto());

            System.out.println("✅ Producto seleccionado: " + productoSeleccionado.getNombreProducto()
                    + " (ID: " + productoSeleccionado.getIdProducto() + ")");
            try {
                voz.speak("Has seleccionado: " + productoSeleccionado.getNombreProducto());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            conn.close();

        } catch (SQLException e) {
            System.err.println("Error al obtener productos: " + e.getMessage());
            estadoActual = "entradaAgregada";
        }
    }
// ----------- MÉTODO AUXILIAR PARA CALCULAR TOTAL CON IVA -----------

    private double calcularTotalConIVA() {
        double subtotal = detalleEntradaActual.getCant() * detalleEntradaActual.getPrecio();
        double impuesto = subtotal * (detalleEntradaActual.getIva() / 100);
        return subtotal + impuesto;
    }
// ----------- MÉTODO PARA MOSTRAR PROVEEDORES (YA EXISTENTE, MEJORADO) -----------

    private void mostrarProveedoreslRealesEntradas() {
        try {
            Connection conn = com.Database.Servicio_Conexion.conectar();
            List<Proveedor> proveedores = Proveedor.getAll(conn, this.UsuarioActual.getIdUsuario());

            if (proveedores.isEmpty()) {
                System.out.println("No hay proveedores disponibles.");
                try {
                    voz.speak("No hay proveedores disponibles en el sistema");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                entradaActual.setIdProv(1); // Valor por defecto
                return;
            }

            System.out.println("\n=== PROVEEDORES DISPONIBLES ===");
            StringBuilder opcionesVoz = new StringBuilder("Selecciona el proveedor para esta entrada. Las opciones son: ");

            for (int i = 0; i < proveedores.size(); i++) {
                Proveedor proveedor = proveedores.get(i);
                System.out.println((i + 1) + ". " + proveedor.getNombre()
                        + " - Teléfono: " + proveedor.getTelefono());
                opcionesVoz.append((i + 1)).append(", ").append(proveedor.getNombre()).append(". ");
            }

            try {
                voz.speak(opcionesVoz.toString());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            int opcionProveedor = obtenerOpcionMenu(proveedores.size());
            Proveedor proveedorSeleccionado = proveedores.get(opcionProveedor - 1);
            entradaActual.setIdProv(proveedorSeleccionado.getIdProveedor());

            System.out.println("✅ Proveedor seleccionado: " + proveedorSeleccionado.getNombre()
                    + " (ID: " + proveedorSeleccionado.getIdProveedor() + ")");
            try {
                voz.speak("Has seleccionado: " + proveedorSeleccionado.getNombre());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            conn.close();

        } catch (SQLException e) {
            System.err.println("Error al obtener proveedores: " + e.getMessage());
            entradaActual.setIdProv(1); // Valor por defecto
        }
    }

//--------- SALIDAS -----------
// Método separado para manejar la creación de salidas
// Método separado para manejar la creación de salidas
    private void crearSalida() {
        try {
            // Mostrar destinos disponibles (similar a mostrar proveedores)
            mostrarDestinosDisponibles();
            estadoActual = "confirmarDestino";
            return;

        } catch (Exception e) {
            System.err.println("Error al crear salida: " + e.getMessage());
            estadoActual = "decidir";
        }
    }
// Método para procesar la creación de salidas completo

    private void procesarCreacionSalida() throws SQLException {
        switch (estadoActual) {
            case "agregarSalida":
                // Inicializar salida
                salidaActual = new Salida();
                crearSalida();
                break;

            case "salidaDestino":
                // Usuario responsable automático (usuario actual)
                int idUsuario = this.UsuarioActual.getIdUsuario();
                salidaActual.setIdUsuario(idUsuario);
                System.out.println("ID de usuario ingresado: " + idUsuario);
                estadoActual = "salidaUsuario";
                break;

            case "salidaUsuario":
                // Fecha automática (fecha actual)
                salidaActual.setFecha(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                System.out.println("Fecha establecida: " + salidaActual.getFecha());

                try {
                    voz.speak("Fecha establecida: " + salidaActual.getFecha());
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }

                estadoActual = "confirmarFechaSalida";
                break;

            case "salidaFecha":
                // Guardar salida en base de datos y obtener ID generado
                Connection conn = com.Database.Servicio_Conexion.conectar();
                salidaActual.save(conn);
                conn.close();

                System.out.println("\n🎉 ¡Salida creada exitosamente con ID: " + salidaActual.getIdSalida() + "!");
                mostrarResumenSalida();

                // Preguntar si desea agregar productos a la salida
                estadoActual = "preguntarAgregarDetallesSalida";
                break;

            case "preguntarAgregarDetallesSalida":
                // Este caso se maneja en el switch principal del asistente
                break;

            case "agregarDetalleSalida":
                // Inicializar detalle de salida
                detalleSalidaActual = new DetalleSalida();
                detalleSalidaActual.setIdSalida(salidaActual.getIdSalida());
                detalleSalidaActual.setEstado(1); // Estado activo por defecto

                // Solicitar ID del producto
                solicitarProductoParaDetalleSalida();
                break;

            case "detalleSalidaProductoId":
                // Solicitar cantidad
                solicitarCantidadDetalleSalida();
                break;

            case "detalleSalidaCantidad":
                // Solicitar precio
                solicitarPrecioDetalleSalida();
                break;

            case "detalleSalidaPrecio":
                // Validar stock disponible antes de guardar
                if (!validarStockDisponible()) {
                    estadoActual = "agregarDetalleSalida";
                    break;
                }

                // Guardar detalle de salida
                Connection connDetalle = com.Database.Servicio_Conexion.conectar();
                detalleSalidaActual.save(connDetalle);

                // Actualizar stock del producto (reducir)
                actualizarStock(detalleSalidaActual.getIdProd(), -detalleSalidaActual.getCant(), connDetalle);

                connDetalle.close();

                System.out.println("\n✅ Producto agregado a la salida exitosamente!");
                System.out.println("📉 Stock actualizado automáticamente");
                // mostrarResumenDetalleSalida();

                estadoActual = "detalleSalidaAgregado";
                break;

            case "detalleSalidaAgregado":
                // Este caso se maneja en el switch principal del asistente
                break;

            default:
                estadoActual = "decidir";
                break;
        }
    }

// ----------- MÉTODOS AUXILIARES PARA DETALLES DE SALIDA (COMPLETOS) -----------
    private void solicitarProductoParaDetalleSalida() {
        try {
            mostrarProductosConStock();
            estadoActual = "confirmarProductoIdSalida";
        } catch (Exception e) {
            System.err.println("Error al solicitar producto: " + e.getMessage());
            estadoActual = "agregarDetalleSalida";
        }
    }

    private void solicitarCantidadDetalleSalida() {
        try {
            voz.speak("Ahora necesito que me digas la cantidad del producto para esta salida");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        int cantidad = obtenerNumeroEntero("Escribe la cantidad del producto");
        detalleSalidaActual.setCant(cantidad);
        System.out.println("Cantidad ingresada: " + cantidad + " unidades");

        try {
            voz.speak("Has ingresado la cantidad: " + cantidad + " unidades");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        estadoActual = "confirmarCantidadDetalleSalida";
    }

    private void solicitarPrecioDetalleSalida() {
        try {
            voz.speak("Ahora necesito que me digas el precio unitario del producto en esta salida");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        double precio = obtenerNumeroDecimal("Escribe el precio unitario del producto");
        detalleSalidaActual.setPrecio(precio);
        System.out.println("Precio ingresado: $" + precio);

        try {
            voz.speak("Has ingresado el precio: " + precio + " dólares");
        } catch (Exception e) {
            System.err.println("Error en síntesis de voz: " + e.getMessage());
        }

        estadoActual = "confirmarPrecioDetalleSalida";
    }

// ----------- MÉTODOS DE VALIDACIÓN Y ACTUALIZACIÓN -----------
    private boolean validarStockDisponible() {
        try {
            Connection conn = com.Database.Servicio_Conexion.conectar();
            Producto producto = Producto.getById(conn, detalleSalidaActual.getIdProd());
            conn.close();

            if (producto == null) {
                System.out.println("❌ Error: Producto no encontrado");
                try {
                    voz.speak("Error: El producto no fue encontrado");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                return false;
            }

            int stockActual = producto.getStock();
            int cantidadSolicitada = detalleSalidaActual.getCant();

            if (stockActual < cantidadSolicitada) {
                System.out.println("❌ Error: Stock insuficiente");
                System.out.println("Stock disponible: " + stockActual + " unidades");
                System.out.println("Cantidad solicitada: " + cantidadSolicitada + " unidades");

                try {
                    voz.speak("Error: Stock insuficiente. Solo hay " + stockActual + " unidades disponibles");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                return false;
            }

            System.out.println("✅ Stock suficiente disponible");
            return true;

        } catch (SQLException e) {
            System.err.println("Error al validar stock: " + e.getMessage());
            return false;
        }
    }

    private void actualizarStock(int idProducto, int cambio, Connection conn) {
        try {
            String sql = "UPDATE Productos SET Stock = Stock + ? WHERE Id_producto = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, cambio);
                ps.setInt(2, idProducto);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar stock: " + e.getMessage());
        }
    }

// ----------- MÉTODOS PARA MOSTRAR INFORMACIÓN -----------
    private void mostrarProductosConStock() {
        try {
            Connection conn = com.Database.Servicio_Conexion.conectar();
            List<Producto> productos = Producto.getAll(conn);

            // Filtrar productos con stock > 0
            List<Producto> productosConStock = new ArrayList<>();
            for (Producto producto : productos) {
                if (producto.getStock() > 0) {
                    productosConStock.add(producto);
                }
            }

            if (productosConStock.isEmpty()) {
                System.out.println("❌ No hay productos con stock disponible.");
                try {
                    voz.speak("No hay productos con stock disponible para salidas");
                } catch (Exception e) {
                    System.err.println("Error en síntesis de voz: " + e.getMessage());
                }
                estadoActual = "salidaAgregada";
                conn.close();
                return;
            }

            System.out.println("\n=== PRODUCTOS CON STOCK DISPONIBLE ===");
            StringBuilder opcionesVoz = new StringBuilder("Selecciona el producto para la salida. Las opciones son: ");

            for (int i = 0; i < productosConStock.size(); i++) {
                Producto producto = productosConStock.get(i);
                System.out.println((i + 1) + ". " + producto.getNombreProducto()
                        + " - Stock disponible: " + producto.getStock()
                        + " - Precio: $" + producto.getPrecio());
                opcionesVoz.append((i + 1)).append(", ").append(producto.getNombreProducto()).append(". ");
            }

            try {
                voz.speak(opcionesVoz.toString());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            int opcionProducto = obtenerOpcionMenu(productosConStock.size());
            Producto productoSeleccionado = productosConStock.get(opcionProducto - 1);
            detalleSalidaActual.setIdProd(productoSeleccionado.getIdProducto());

            System.out.println("✅ Producto seleccionado: " + productoSeleccionado.getNombreProducto()
                    + " (ID: " + productoSeleccionado.getIdProducto() + ")");
            System.out.println("📦 Stock disponible: " + productoSeleccionado.getStock() + " unidades");

            try {
                voz.speak("Has seleccionado: " + productoSeleccionado.getNombreProducto()
                        + ". Stock disponible: " + productoSeleccionado.getStock() + " unidades");
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            conn.close();

        } catch (SQLException e) {
            System.err.println("Error al obtener productos: " + e.getMessage());
            estadoActual = "salidaAgregada";
        }
    }


    /*
    |                    |
    |----- Estados  -----|
    |                    |
     */
    // Método auxiliar para verificar si un estado pertenece al proceso de productos
    private boolean esEstadoDeProducto(String estado) {
        return estado.equals("agregarProducto")
                || estado.equals("productoNombre")
                || estado.equals("productoPrecio")
                || estado.equals("productoCantidad")
                || estado.equals("productoPrecioUnitario")
                || estado.equals("productoIVA")
                || estado.equals("productoPrecioInicial")
                || estado.equals("productoTipoMaterial")
                || estado.equals("productoAgregado")
                || estado.equals("confirmarNombre")
                || estado.equals("confirmarPrecio")
                || estado.equals("confirmarCantidad")
                || estado.equals("confirmarPrecioUnitario")
                || estado.equals("confirmarIVA")
                || estado.equals("confirmarPrecioInicial");
    }

    private boolean esEstadoDeEntrada(String estado) {
        return estado.equals("agregarEntrada")
                || estado.equals("entradaProveedor")
                || estado.equals("entradaUsuario")
                || estado.equals("entradaFecha")
                || estado.equals("entradaAgregada")
                || estado.equals("confirmarProveedor")
                || estado.equals("confirmarUsuarioEntrada")
                || estado.equals("confirmarFechaEntrada")
                || // Nuevos estados para detalles de entrada
                estado.equals("preguntarAgregarDetalles")
                || estado.equals("agregarDetalleEntrada")
                || estado.equals("detalleProductoId")
                || estado.equals("detalleCantidad")
                || estado.equals("detallePrecio")
                || estado.equals("detalleIVA")
                || estado.equals("confirmarProductoId")
                || estado.equals("confirmarCantidadDetalle")
                || estado.equals("confirmarPrecioDetalle")
                || estado.equals("confirmarIVADetalle")
                || estado.equals("detalleAgregado");
    }

    private boolean esEstadoDeSalida(String estado) {
        return estado.equals("agregarSalida")
                || estado.equals("salidaDestino")
                || estado.equals("salidaUsuario")
                || estado.equals("salidaFecha")
                || estado.equals("salidaAgregada")
                || estado.equals("confirmarDestino")
                || estado.equals("confirmarUsuarioSalida")
                || estado.equals("confirmarFechaSalida")
                || // nuevos estados para detalles de salidas
                estado.equals("preguntarAgregarDetallesSalida")
                || estado.equals("agregarDetalleSalida")
                || estado.equals("detalleSalidaProductoId")
                || estado.equals("detalleSalidaCantidad")
                || estado.equals("detalleSalidaPrecio")
                || estado.equals("confirmarProductoIdSalida")
                || estado.equals("confirmarCantidadDetalleSalida")
                || estado.equals("confirmarPrecioDetalleSalida")
                || estado.equals("detalleSalidaAgregado")
                || estado.equals("salidaAgregada");

    }

    /*
    |                    |
    |----- Mostrar  -----|
    |                    |
     */
    private void mostrarResumenDetalleEntrada() {
        System.out.println("\n=== RESUMEN DEL DETALLE DE ENTRADA ===");
        System.out.println("ID Entrada: " + detalleEntradaActual.getIdEntrada());
        System.out.println("ID Producto: " + detalleEntradaActual.getIdProd());
        System.out.println("Cantidad: " + detalleEntradaActual.getCant());
        System.out.println("Precio: $" + detalleEntradaActual.getPrecio());
        System.out.println("IVA: " + detalleEntradaActual.getIva() + "%");
        System.out.println("Estado: " + (detalleEntradaActual.getEstado() == 1 ? "Activo" : "Inactivo"));
        System.out.println("=====================================\n");
    }

    private void mostrarTiposDeMaterialReales() {
        try {
            // Descomentar y usar cuando tengas la conexión configurada

            Connection conn = com.Database.Servicio_Conexion.conectar(); // Implementa este método según tu configuración
            List<TipoDeMaterial> materiales = TipoDeMaterial.getAll(conn);

            if (materiales.isEmpty()) {
                System.out.println("No hay tipos de material disponibles.");
                productoActual.setIdTM(1); // Valor por defecto
                return;
            }

            System.out.println("Tipos de material disponibles:");
            StringBuilder opcionesVoz = new StringBuilder("Selecciona el tipo de material. Las opciones son: ");

            for (int i = 0; i < materiales.size(); i++) {
                TipoDeMaterial material = materiales.get(i);
                System.out.println((i + 1) + ". " + material.getDescripcionTp());
                opcionesVoz.append((i + 1)).append(", ").append(material.getDescripcionTp()).append(". ");
            }

            try {
                voz.speak(opcionesVoz.toString());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            int opcionMaterial = obtenerOpcionMenu(materiales.size());
            TipoDeMaterial materialSeleccionado = materiales.get(opcionMaterial - 1);
            productoActual.setIdTM(materialSeleccionado.getIdTM());

            System.out.println("✅ Tipo de material establecido: " + materialSeleccionado.getDescripcionTp()
                    + " (ID: " + materialSeleccionado.getIdTM() + ")");
            try {
                voz.speak("Has seleccionado: " + materialSeleccionado.getDescripcionTp());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            conn.close();

            // Implementación temporal (reemplazar con el código de arriba cuando tengas la conexión)
            //mostrarTiposDeMaterial();
        } catch (Exception e) {
            System.err.println("Error al obtener tipos de material: " + e.getMessage());
            productoActual.setIdTM(1); // Valor por defecto
        }
    }

    private void mostrarDestinosDisponibles() throws IOException {
        try {
            voz.speak("Por favor, selecciona el destino para esta salida. Dime el número de opción");
            System.out.println("\n=== DESTINOS DISPONIBLES ===");
            Connection conn = com.Database.Servicio_Conexion.conectar(); // Implementa este método según tu configuración

            // Obtener los tipos de destino desde la base de datos
            List<TipoDestino> tiposDestino = TipoDestino.getAll(conn);

            if (tiposDestino.isEmpty()) {
                System.out.println("❌ No hay destinos disponibles en la base de datos.");
                voz.speak("No hay destinos disponibles");
                return;
            }

            // Mostrar los destinos disponibles
            for (int i = 0; i < tiposDestino.size(); i++) {
                TipoDestino destino = tiposDestino.get(i);
                System.out.println((i + 1) + ". " + destino.getDescripcionDestino());
                voz.speak((i + 1) + ". " + destino.getDescripcionDestino());
            }

            // Obtener la opción seleccionada
            int opcionDestino = obtenerOpcionMenu(tiposDestino.size());

            // Obtener el destino seleccionado (ajustar índice)
            TipoDestino destinoSeleccionado = tiposDestino.get(opcionDestino - 1);

            // Guardar el ID real del destino (no el índice del menú)
            salidaActual.setIdDestino(destinoSeleccionado.getIdDestino());

            System.out.println("✅ Destino seleccionado: " + destinoSeleccionado.getDescripcionDestino()
                    + " (ID: " + destinoSeleccionado.getIdDestino() + ")");

            try {
                voz.speak("Has seleccionado: " + destinoSeleccionado.getDescripcionDestino());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            voz.speak("Error al cargar los destinos desde la base de datos");
        } catch (Exception e) {
            System.err.println("Error al mostrar destinos: " + e.getMessage());
        }
    }

    private void mostrarProveedoreslReales() {
        try {
            // Descomentar y usar cuando tengas la conexión configurada

            Connection conn = com.Database.Servicio_Conexion.conectar(); // Implementa este método según tu configuración
            List<Proveedor> proveedores = Proveedor.getAll(conn, this.UsuarioActual.getIdUsuario());

            if (proveedores.isEmpty()) {
                System.out.println("No hay tipos de proveedores disponibles.");
                entradaActual.setIdProv(1); // Valor por defecto
                return;
            }

            System.out.println("Tipos de material disponibles:");
            StringBuilder opcionesVoz = new StringBuilder("Selecciona el proveedor. Las opciones son: ");

            for (int i = 0; i < proveedores.size(); i++) {
                Proveedor proveedor = proveedores.get(i);
                System.out.println((i + 1) + ". " + proveedor.getNombre());
                opcionesVoz.append((i + 1)).append(", ").append(proveedor.getNombre()).append(". ");
            }

            try {
                voz.speak(opcionesVoz.toString());
            } catch (Exception e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            int opcionProveedor = obtenerOpcionMenu(proveedores.size());
            Proveedor proveedorSeleccionado = proveedores.get(opcionProveedor - 1);
            entradaActual.setIdProv(proveedorSeleccionado.getIdProveedor());

            System.out.println("✅ Tipo de material establecido: " + proveedorSeleccionado.getNombre()
                    + " (ID: " + proveedorSeleccionado.getIdProveedor() + ")");
            try {
                voz.speak("Has seleccionado: " + proveedorSeleccionado.getNombre());
            } catch (IOException e) {
                System.err.println("Error en síntesis de voz: " + e.getMessage());
            }

            conn.close();

            // Implementación temporal (reemplazar con el código de arriba cuando tengas la conexión)
            //mostrarTiposDeMaterial();
        } catch (SQLException e) {
            System.err.println("Error al obtener proveedores: " + e.getMessage());
            productoActual.setIdTM(1); // Valor por defecto
        }
    }

// Método auxiliar para mostrar el resumen del producto creado
    private void mostrarResumenProducto() {
        System.out.println("   📦 Producto: " + productoActual.getNombreProducto());
        System.out.println("   💰 Precio: $" + productoActual.getPrecio());
        System.out.println("   💵 Precio Unitario: $" + productoActual.getPrecioUnitario());
        System.out.println("   💲 Precio Inicial: $" + productoActual.getPrecioInicial());
        System.out.println("   📊 Stock: " + productoActual.getStock() + " unidades");
        System.out.println("   📈 IVA: " + productoActual.getIva() + "%");
        System.out.println("   🏷️ Tipo Material ID: " + productoActual.getIdTM());
        System.out.println("   ✅ Estado: " + (productoActual.getEstado() == 1 ? "Activo" : "Inactivo"));
    }
// Método auxiliar para mostrar el resumen de la entrada creada

    private void mostrarResumenEntrada() {
        System.out.println("   📦 ID Entrada: " + entradaActual.getIdEntrada());
        System.out.println("   🏭 ID Proveedor: " + entradaActual.getIdProv());
        System.out.println("   👤 ID Usuario: " + entradaActual.getIdUsuario());
        System.out.println("   📅 Fecha: " + entradaActual.getFecha());
    }

// Método auxiliar para mostrar el resumen de la salida creada
    private void mostrarResumenSalida() {
        System.out.println("   📦 ID Salida: " + salidaActual.getIdSalida());
        System.out.println("   🎯 ID Destino: " + salidaActual.getIdDestino());
        System.out.println("   👤 ID Usuario: " + salidaActual.getIdUsuario());
        System.out.println("   📅 Fecha: " + salidaActual.getFecha());
    }

    /*
    |                    |
    |----- Recursos -----|
    |                    |
     */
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
