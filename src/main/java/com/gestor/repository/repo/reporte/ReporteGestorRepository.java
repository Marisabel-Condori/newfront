package com.gestor.repository.repo.reporte;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gestor.repository.entity.GestoreEntity;

@Repository
public interface ReporteGestorRepository extends JpaRepository<GestoreEntity, Long> {
    @Query(value = """
        SELECT 
            a.regional,
            a.Negocio,
            a.CANAL_VENTA,
            COUNT(*) AS total_negocio,
            SUM(b.tarifa) as total_tarifa
        FROM GSVNT_ALTAS_INSTANCIAS a JOIN COMGES_SERVICIO_TARIFAS b ON a.COMBO_PLAY=b.COMBO_PLAY
        WHERE a.FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
        AND a.FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
        and (:regionales IS NULL OR a.regional IN (:listaregionales))
        and (:negocios IS NULL OR b.negocio IN (:listanegocios))
        AND (:canalVentas IS NULL OR a.CANAL_VENTA IN (:listacanalventas))
        GROUP BY a.regional,a.CANAL_VENTA, a.negocio
        ORDER BY a.regional,a.CANAL_VENTA, a.negocio
        """, nativeQuery = true)
    List<Object[]> resumenPorRegionalNegocio(
            @Param("fechaInicio") String fechaInicio,
            @Param("fechaFin") String fechaFin,
            @Param("listanegocios") List<String> listanegocios,
            @Param("listaregionales") List<String> listaregionales,
            @Param("listacanalventas") List<String> listacanalventas,
            @Param("negocios") String negocios,
            @Param("regionales") String regionales,
            @Param("canalVentas") String canalVentas
    );

    @Query(value = """
        SELECT 
            a.regional,
            a.CANAL_VENTA,
            a.negocio,
            a.combo_play,
            COUNT(*) AS total_servicio,
            SUM(b.tarifa) as total_tarifa
        FROM GSVNT_ALTAS_INSTANCIAS a JOIN COMGES_SERVICIO_TARIFAS b ON a.COMBO_PLAY=b.COMBO_PLAY
        WHERE a.FECHA_INSTALACION >= TO_DATE(:fechaInicio, 'dd/mm/yyyy') 
        AND a.FECHA_INSTALACION < TO_DATE(:fechaFin, 'dd/mm/yyyy') 
        and (:regionales IS NULL OR a.regional IN (:listaregionales))
        AND (:servicios IS NULL OR a.combo_play IN (:listaservicios))
        AND (:canalVentas IS NULL OR a.CANAL_VENTA IN (:listacanalventas))
        GROUP BY a.regional,a.CANAL_VENTA,a.negocio,a.combo_play
        ORDER BY a.regional,a.CANAL_VENTA,a.negocio,a.combo_play
        """, nativeQuery = true)
    List<Object[]> consultaRegionalServicio(
            @Param("fechaInicio") String fechaInicio,
            @Param("fechaFin") String fechaFin,
            @Param("listaservicios") List<String> listaservicios,
            @Param("listaregionales") List<String> listaregionales,
            @Param("listacanalventas") List<String> listacanalventas,
            @Param("servicios") String servicios,
            @Param("regionales") String regionales,
            @Param("canalVentas") String canalVentas
    );
}
