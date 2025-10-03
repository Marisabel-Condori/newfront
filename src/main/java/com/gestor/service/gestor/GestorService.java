package com.gestor.service.gestor;

import java.sql.Timestamp; // *** CORRECCIÓN CLAVE: Usar java.sql.Timestamp ***
import java.util.List;

import com.gestor.controller.dto.GestorDTO;
import com.gestor.controller.dto.GestorListaDTO;
import com.gestor.repository.repo.gestor.GestoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GestorService {

    @Autowired
    private GestoreRepository repo;

    /**
     * Convierte un Object (proveniente de la consulta nativa) a Long de forma segura.
     * Maneja valores nulos y tipos como BigInteger/String, devolviendo null si no es válido.
     * @param value El objeto a convertir.
     * @return Long o null.
     */
    private Long safeParseLong(Object value) {
        if (value == null) {
            return null;
        }
        
        // Convertir cualquier objeto (String, BigInteger, etc.) a su representación de cadena.
        String valueStr = String.valueOf(value);
        
        // Prevenir NumberFormatException si la cadena es "null" o vacía
        if (valueStr.isEmpty() || valueStr.equalsIgnoreCase("null")) {
            return null;
        }
        
        try {
            return Long.valueOf(valueStr);
        } catch (NumberFormatException e) {
            // Si hay un error de formato numérico, registra y devuelve null para no abortar la aplicación
            System.err.println("Error al parsear a Long el valor: " + valueStr);
            return null;
        }
    }

    /**
     * Convierte un Object (Timestamp o String) a String de fecha de forma segura.
     * @param value El objeto a convertir.
     * @return String de la fecha o null.
     */
    private String safeParseDate(Object value) {
        if (value == null) {
            return null;
        }
        
        // Si es un Timestamp de SQL, usa su toString().
        if (value instanceof Timestamp) {
            return ((Timestamp) value).toString();
        }
        
        // Para cualquier otro objeto (String u otros tipos), usa String.valueOf()
        return String.valueOf(value);
    }

    public List<GestorDTO> obtenerListaGestor(String nombre) {
        // Aseguramos que el nombre no sea null para la consulta, aunque JpaRepository lo maneja
        String nombreSeguro = (nombre != null) ? nombre : "";
        
        List<Object[]> resultados = repo.consultaGestor(nombreSeguro);
        
        return resultados.stream()
            .map(this::mapToGestor)
            .toList();
    }
    public List<GestorListaDTO> obtenerListaGestorNombre(String nombre) {
        // Aseguramos que el nombre no sea null para la consulta, aunque JpaRepository lo maneja
        String nombreSeguro = (nombre != null) ? nombre : "";
        
        List<Object[]> resultados = repo.buscarNombresDeGestores(nombreSeguro);
        
        return resultados.stream()
            .map(this::mapToGestorNombre)
            .toList();
    }
    

    private GestorDTO mapToGestor(Object[] resultado){
        
        // 1. Manejo seguro de fechas usando la utilidad:
        String fechaInstalacionStr = safeParseDate(resultado[10]);
        String fechaSolicitudStr = safeParseDate(resultado[13]);

        return GestorDTO.builder()
            // 2. Strings: El casting es generalmente seguro si el valor es String.
            .regional((String) resultado[0])
            .gestor((String) resultado[2])
            .nombre_cliente((String) resultado[4])
            .descripcion((String) resultado[8])
            .negocio((String) resultado[9])
            
            // 3. Longs: Usamos safeParseLong para manejar nulos y NumberFormatException
            .cuenta(safeParseLong(resultado[3]))
            .instancia_ftt(safeParseLong(resultado[5]))
            .instancia(safeParseLong(resultado[6]))
            .tarifa(safeParseLong(resultado[11]))
            
            // 4. Fechas
            .fecha_instalacion(fechaInstalacionStr)
            .fecha_solicitud(fechaSolicitudStr)
            
            .build();
    }

    private GestorListaDTO mapToGestorNombre(Object[] resultado){

        return GestorListaDTO.builder()
            .id(safeParseLong(resultado[0]))
            .gestor((String) resultado[1])
            .build();
    }
    
}
