package com.gestor.repository.repo.altaAgrupada;
import com.gestor.repository.entity.AltaAgrupadaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AltaAgrupadaRepository extends JpaRepository<AltaAgrupadaEntity,Long>{

    @Query(value= """
            SELECT *
            FROM GSVNT_ALTAS_AGRUPADAS
            WHERE UPPER(GESTOR) LIKE '%' || UPPER(:nombreGestor) || '%'
            ORDER BY REGIONAL
            """, nativeQuery=true)
    List<Object[]> consultaAltaAgrupada(@Param("nombreGestor")String nombreGestor);
}
