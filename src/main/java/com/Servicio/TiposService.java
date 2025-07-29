package com.Servicio;

import com.Database.Servicio_Conexion;
import com.Modelo.Local;
import com.Modelo.LocalDetallado;
import com.Modelo.TipoDePuesto;
import com.Modelo.UsuariosDetallados;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Servicio de negocio para operaciones relacionadas con Tipos de Puesto y Locales
 * @author Carlos Cusme
 */
public class TiposService {
    
    private static final Logger LOGGER = Logger.getLogger(TiposService.class.getName());
    
    /**
     * Resultado de operación genérico
     */
    public static class ResultadoOperacion {
        private final boolean exito;
        private final String mensaje;
        private final Object datos;
        
        public ResultadoOperacion(boolean exito, String mensaje) {
            this(exito, mensaje, null);
        }
        
        public ResultadoOperacion(boolean exito, String mensaje, Object datos) {
            this.exito = exito;
            this.mensaje = mensaje;
            this.datos = datos;
        }
        
        public boolean isExito() { return exito; }
        public String getMensaje() { return mensaje; }
        public Object getDatos() { return datos; }
    }
    
    /**
     * Estadísticas de locales y tipos
     */
    public static class EstadisticasTipos {
        private int totalLocales;
        private int totalTipos;
        private String tipoMasUsado;
        private Map<String, Long> distribucionTipos;
        private List<LocalDetallado> localesRecientes;
        
        public int getTotalLocales() { return totalLocales; }
        public void setTotalLocales(int totalLocales) { this.totalLocales = totalLocales; }
        
        public int getTotalTipos() { return totalTipos; }
        public void setTotalTipos(int totalTipos) { this.totalTipos = totalTipos; }
        
        public String getTipoMasUsado() { return tipoMasUsado; }
        public void setTipoMasUsado(String tipoMasUsado) { this.tipoMasUsado = tipoMasUsado; }
        
        public Map<String, Long> getDistribucionTipos() { return distribucionTipos; }
        public void setDistribucionTipos(Map<String, Long> distribucionTipos) { 
            this.distribucionTipos = distribucionTipos; 
        }
        
        public List<LocalDetallado> getLocalesRecientes() { return localesRecientes; }
        public void setLocalesRecientes(List<LocalDetallado> localesRecientes) { 
            this.localesRecientes = localesRecientes; 
        }
    }
    
    // === OPERACIONES DE TIPOS DE PUESTO ===
    
    /**
     * Obtiene todos los tipos de puesto disponibles
     */
    public static ResultadoOperacion obtenerTodosTipos() {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            List<TipoDePuesto> tipos = TipoDePuesto.getAll(conn);
            LOGGER.info("Obtenidos " + tipos.size() + " tipos de puesto");
            
            return new ResultadoOperacion(true, "Tipos obtenidos correctamente", tipos);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al obtener tipos de puesto", e);
            return new ResultadoOperacion(false, "Error al acceder a los datos: " + e.getMessage());
        }
    }
    
    /**
     * Crea un nuevo tipo de puesto
     */
    public static ResultadoOperacion crearTipoPuesto(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return new ResultadoOperacion(false, "La descripción es requerida");
        }
        
        final String descripcionFinal = descripcion.trim(); // Variable final para lambda
        
        if (descripcionFinal.length() > 100) {
            return new ResultadoOperacion(false, "La descripción no puede exceder 100 caracteres");
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            // Verificar duplicados - usando variable final
            List<TipoDePuesto> tiposExistentes = TipoDePuesto.getAll(conn);
            boolean existe = tiposExistentes.stream()
                .anyMatch(tipo -> tipo.getDescripcion().equalsIgnoreCase(descripcionFinal));
            
            if (existe) {
                return new ResultadoOperacion(false, "Ya existe un tipo de puesto con esa descripción");
            }
            
            // Crear nuevo tipo
            TipoDePuesto nuevoTipo = new TipoDePuesto();
            nuevoTipo.setDescripcion(descripcionFinal);
            nuevoTipo.save(conn);
            
            LOGGER.info("Nuevo tipo de puesto creado: " + descripcionFinal);
            
            return new ResultadoOperacion(true, "Tipo de puesto creado correctamente", nuevoTipo);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al crear tipo de puesto", e);
            return new ResultadoOperacion(false, "Error al guardar en base de datos: " + e.getMessage());
        }
    }
    
    /**
     * Elimina un tipo de puesto
     */
    public static ResultadoOperacion eliminarTipoPuesto(int idTipo) {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            // Verificar que existe
            TipoDePuesto tipo = TipoDePuesto.getById(conn, idTipo);
            if (tipo == null) {
                return new ResultadoOperacion(false, "El tipo de puesto no existe");
            }
            
            // Verificar que no está en uso
            List<Local> localesConTipo = Local.getAll(conn).stream()
                .filter(local -> local.getIdPuesto() == idTipo)
                .collect(Collectors.toList());
            
            if (!localesConTipo.isEmpty()) {
                return new ResultadoOperacion(false, 
                    "No se puede eliminar el tipo porque está siendo usado por " + 
                    localesConTipo.size() + " local(es)");
            }
            
            tipo.delete(conn);
            LOGGER.info("Tipo de puesto eliminado: " + tipo.getDescripcion());
            
            return new ResultadoOperacion(true, "Tipo de puesto eliminado correctamente");
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al eliminar tipo de puesto", e);
            return new ResultadoOperacion(false, "Error al eliminar de base de datos: " + e.getMessage());
        }
    }
    
    // === OPERACIONES DE LOCALES ===
    
    /**
     * Obtiene todos los locales de un usuario
     */
    public static ResultadoOperacion obtenerLocalesUsuario(int idUsuario) {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuario);
            LOGGER.info("Obtenidos " + locales.size() + " locales para usuario " + idUsuario);
            
            return new ResultadoOperacion(true, "Locales obtenidos correctamente", locales);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al obtener locales del usuario", e);
            return new ResultadoOperacion(false, "Error al acceder a los datos: " + e.getMessage());
        }
    }
    
    /**
     * Crea un nuevo local
     */
    public static ResultadoOperacion crearLocal(int idUsuario, String descripcion, int idTipoPuesto) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return new ResultadoOperacion(false, "La descripción del local es requerida");
        }
        
        final String descripcionFinal = descripcion.trim(); // Variable final para lambda
        
        if (descripcionFinal.length() > 200) {
            return new ResultadoOperacion(false, "La descripción no puede exceder 200 caracteres");
        }
        
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            // Verificar que el tipo existe
            TipoDePuesto tipo = TipoDePuesto.getById(conn, idTipoPuesto);
            if (tipo == null) {
                return new ResultadoOperacion(false, "El tipo de puesto seleccionado no existe");
            }
            
            // Verificar duplicados - usando variable final
            List<LocalDetallado> localesExistentes = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuario);
            boolean existe = localesExistentes.stream()
                .anyMatch(local -> local.getDescripcionLocal().equalsIgnoreCase(descripcionFinal));
            
            if (existe) {
                return new ResultadoOperacion(false, "Ya tiene un local con esa descripción");
            }
            
            // Crear nuevo local
            Local nuevoLocal = new Local();
            nuevoLocal.setIdUsuario(idUsuario);
            nuevoLocal.setDescripcionLocal(descripcionFinal);
            nuevoLocal.setIdPuesto(idTipoPuesto);
            nuevoLocal.save(conn);
            
            LOGGER.info("Nuevo local creado: " + descripcionFinal + " (Usuario: " + idUsuario + ")");
            
            return new ResultadoOperacion(true, "Local creado correctamente", nuevoLocal);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al crear local", e);
            return new ResultadoOperacion(false, "Error al guardar en base de datos: " + e.getMessage());
        }
    }
    
    // === OPERACIONES DE FILTRADO ===
    
    /**
     * Filtra locales por criterios específicos
     */
    public static List<LocalDetallado> filtrarLocales(List<LocalDetallado> locales, 
                                                     String filtroTexto, String filtroTipo) {
        final String textoFinal = filtroTexto != null ? filtroTexto.toLowerCase().trim() : null;
        final String tipoFinal = filtroTipo;
        
        return locales.stream()
            .filter(local -> {
                // Filtro por texto
                if (textoFinal != null && !textoFinal.isEmpty()) {
                    if (!local.getDescripcionLocal().toLowerCase().contains(textoFinal) &&
                        !String.valueOf(local.getIdLocal()).contains(textoFinal)) {
                        return false;
                    }
                }
                
                // Filtro por tipo
                if (tipoFinal != null && !"Todos".equals(tipoFinal) && !tipoFinal.trim().isEmpty()) {
                    if (!local.getPuesto().equals(tipoFinal)) {
                        return false;
                    }
                }
                
                return true;
            })
            .collect(Collectors.toList());
    }
    
    /**
     * Ordena locales según el criterio especificado
     */
    public static List<LocalDetallado> ordenarLocales(List<LocalDetallado> locales, String criterio) {
        if (criterio == null) return new ArrayList<>(locales);
        
        return locales.stream()
            .sorted((a, b) -> {
                switch (criterio) {
                    case "ID Ascendente":
                        return Integer.compare(a.getIdLocal(), b.getIdLocal());
                    case "ID Descendente":
                        return Integer.compare(b.getIdLocal(), a.getIdLocal());
                    case "Descripción A-Z":
                        return a.getDescripcionLocal().compareToIgnoreCase(b.getDescripcionLocal());
                    case "Descripción Z-A":
                        return b.getDescripcionLocal().compareToIgnoreCase(a.getDescripcionLocal());
                    case "Tipo de Puesto A-Z":
                        return a.getPuesto().compareToIgnoreCase(b.getPuesto());
                    case "Tipo de Puesto Z-A":
                        return b.getPuesto().compareToIgnoreCase(a.getPuesto());
                    default:
                        return 0;
                }
            })
            .collect(Collectors.toList());
    }
    
    // === OPERACIONES DE ESTADÍSTICAS ===
    
    /**
     * Genera estadísticas completas sobre tipos y locales
     */
    public static ResultadoOperacion generarEstadisticas(int idUsuario) {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            EstadisticasTipos stats = new EstadisticasTipos();
            
            // Obtener datos
            List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuario);
            List<TipoDePuesto> tipos = TipoDePuesto.getAll(conn);
            
            // Estadísticas básicas
            stats.setTotalLocales(locales.size());
            stats.setTotalTipos(tipos.size());
            
            // Distribución por tipos
            Map<String, Long> distribucion = locales.stream()
                .collect(Collectors.groupingBy(LocalDetallado::getPuesto, Collectors.counting()));
            stats.setDistribucionTipos(distribucion);
            
            // Tipo más usado
            String tipoMasUsado = distribucion.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("N/A");
            stats.setTipoMasUsado(tipoMasUsado);
            
            // Locales recientes (últimos 5 por ID)
            List<LocalDetallado> recientes = locales.stream()
                .sorted((a, b) -> Integer.compare(b.getIdLocal(), a.getIdLocal()))
                .limit(5)
                .collect(Collectors.toList());
            stats.setLocalesRecientes(recientes);
            
            LOGGER.info("Estadísticas generadas para usuario " + idUsuario);
            
            return new ResultadoOperacion(true, "Estadísticas generadas correctamente", stats);
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al generar estadísticas", e);
            return new ResultadoOperacion(false, "Error al generar estadísticas: " + e.getMessage());
        }
    }
    
    // === OPERACIONES DE VALIDACIÓN ===
    
    /**
     * Valida la integridad de los datos de tipos y locales
     */
    public static ResultadoOperacion validarIntegridad(int idUsuario) {
        try (Connection conn = Servicio_Conexion.conectar()) {
            if (conn == null) {
                return new ResultadoOperacion(false, "No se pudo conectar a la base de datos");
            }
            
            List<String> errores = new ArrayList<>();
            
            // Obtener datos
            List<LocalDetallado> locales = UsuariosDetallados.getLocalesPorUsuario(conn, idUsuario);
            List<TipoDePuesto> tipos = TipoDePuesto.getAll(conn);
            
            // Validar que todos los locales tengan tipos válidos
            for (LocalDetallado local : locales) {
                boolean tipoExiste = tipos.stream()
                    .anyMatch(tipo -> tipo.getIdPuesto() == local.getIdPuesto());
                
                if (!tipoExiste) {
                    errores.add("Local '" + local.getDescripcionLocal() + 
                               "' tiene un tipo de puesto inválido: " + local.getIdPuesto());
                }
            }
            
            if (errores.isEmpty()) {
                LOGGER.info("Validación de integridad exitosa para usuario " + idUsuario);
                return new ResultadoOperacion(true, "Validación de integridad exitosa");
            } else {
                String mensajeErrores = String.join("\n", errores);
                LOGGER.warning("Errores de integridad encontrados para usuario " + idUsuario);
                return new ResultadoOperacion(false, "Se encontraron errores de integridad", errores);
            }
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error al validar integridad", e);
            return new ResultadoOperacion(false, "Error al validar integridad: " + e.getMessage());
        }
    }
}