package com.gestor.repository.repo.paquete;

import com.gestor.repository.entity.GestoreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

//Estoy usando la entity Gestore como entidad de pibote para hacer las peticiones
//Asumo que existe esta entidad correctamente mapeada en la BD de oracle
@Repository
public interface PaqueteRepository extends JpaRepository<GestoreEntity, Long> {
    @Query(value = """
            SELECT DISTINCT cst.NEGOCIO
            FROM COMGES_SERVICIO_TARIFAS cst
            ORDER BY cst.NEGOCIO ASC
            """, nativeQuery = true)
    List<String> listaNegocios();

    @Query(value = """
            SELECT DISTINCT cst.COMBO_PLAY
            FROM COMGES_SERVICIO_TARIFAS cst
            WHERE cst.NEGOCIO = :negocio
            ORDER BY cst.COMBO_PLAY ASC
            """, nativeQuery = true)
    List<String> listaComboplay(@Param("negocio") String negocio);
}
