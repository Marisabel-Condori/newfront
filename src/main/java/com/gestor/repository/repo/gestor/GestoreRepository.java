package com.gestor.repository.repo.gestor;

import com.gestor.repository.entity.GestoreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GestoreRepository extends JpaRepository<GestoreEntity, Long> {

    @Query(value= """
        SELECT
            ges.REGIONAL,
            GES.ID_CLIENTE,
            GES.nombre_completo AS GESTOR,
            ALT.CUENTA_DES AS CUENTA,
            ALT.NOMBRE_CLIENTE,
            ALT.INSTANCIA_ftt,
            ALT.id_INSTANCIA,
            ALT.INSTANCIA,
            TAR.DESCRIPCION,
            TAR.NEGOCIO,
            ALT.FECHA_INSTALACION_INS AS FECHA_INSTALACION,
            TAR.TARIFA,
            (TAR.TARIFA*0.3) AS COMISION_ADELANTADA,
            ALT.FECHA_ALTA_INS AS FECHA_SOLICITUD,
            CASE ALT.COMISIONA WHEN 'NO' THEN 'NO' ELSE 'SI' END AS CUMPLIO_META,
            CASE ALT.COMISIONA WHEN 'NO' THEN 0 ELSE (TAR.TARIFA*0.3) END AS PAGO_COMISION
        FROM COMGES_ALTA_SERVICIO ALT
        JOIN COMGES_SERVICIO_TARIFAS TAR ON ALT.ID_SERVICIO_TARIFA = TAR.ID_SERVICIO_TARIFA
        JOIN COMGES_GESTORES GES ON ALT.id_gestor = GES.id_cliente
        WHERE TAR.TARIFA > 0
          AND GES.ID_CLIENTE NOT IN ('1000','171311487','171064362')
          AND FECHA_INSTALACION_INS >= TO_DATE('01/01/2025', 'dd/mm/yyyy') 
          AND FECHA_INSTALACION_INS < TO_DATE('01/02/2025', 'dd/mm/yyyy')
          AND GES.FECHA_BAJA IS NULL
          AND UPPER(GES.nombre_completo) LIKE '%' || UPPER(:nombreGestor) || '%'
        ORDER BY ges.REGIONAL, ges.nombre_completo, ALT.FECHA_INSTALACION_INS, ALT.CUENTA_DES, ALT.INSTANCIA
        """,
        nativeQuery = true)
    List<Object[]> consultaGestor(@Param("nombreGestor") String nombreGestor);

        @Query(value= """
        SELECT DISTINCT 
            GES.ID_CLIENTE,
            GES.nombre_completo
        FROM COMGES_GESTORES GES
        WHERE 
            GES.FECHA_BAJA IS NULL
            AND UPPER(GES.nombre_completo) LIKE '%' || UPPER(:filtroNombre) || '%'
            -- Excluir IDs si es necesario, replicando la lógica de la query principal
            AND GES.ID_CLIENTE NOT IN ('1000','171311487','171064362')
        ORDER BY GES.nombre_completo
        """,
        nativeQuery = true)
    List<Object[]> buscarNombresDeGestores(@Param("filtroNombre") String filtroNombre);

}
