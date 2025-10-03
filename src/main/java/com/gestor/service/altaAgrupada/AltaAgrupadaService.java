package com.gestor.service.altaAgrupada;

import java.util.List;

import com.gestor.controller.dto.AltaAgrupadaDTO;
import com.gestor.repository.repo.altaAgrupada.AltaAgrupadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AltaAgrupadaService {

    @Autowired
    private AltaAgrupadaRepository repo;

    public List<AltaAgrupadaDTO> obtenerListaAltaAgrupada(String nombre) {
        List<Object[]> resultados = repo.consultaAltaAgrupada(nombre);
        return resultados.stream()
        .map(this::mapToAltaAgrupada)
        .toList();
    }

    private AltaAgrupadaDTO mapToAltaAgrupada(Object[] resultado){

        return AltaAgrupadaDTO.builder()
            .regional((String) resultado[0])
            .gestor((String) resultado[1])
            .combo_play((String)resultado[2])
            .Mes202408(Long.valueOf(String.valueOf(resultado[3])))
            .Mes202409(Long.valueOf(String.valueOf(resultado[4])))
            .Mes202410(Long.valueOf(String.valueOf(resultado[5])))
            .Mes202411(Long.valueOf(String.valueOf(resultado[6])))
            .Mes202412(Long.valueOf(String.valueOf(resultado[7])))
            .Mes202501(Long.valueOf(String.valueOf(resultado[8])))
            .Mes202502(Long.valueOf(String.valueOf(resultado[9])))
            .Mes202503(Long.valueOf(String.valueOf(resultado[10])))
            .Mes202504(Long.valueOf(String.valueOf(resultado[11])))
            .Mes202505(Long.valueOf(String.valueOf(resultado[12])))
            .Mes202506(Long.valueOf(String.valueOf(resultado[13])))
            .Mes202507(Long.valueOf(String.valueOf(resultado[14])))
            .Mes202508(Long.valueOf(String.valueOf(resultado[15])))
            .Mes202509(Long.valueOf(String.valueOf(resultado[16])))
            .total(Long.valueOf(String.valueOf(resultado[17])))
            .build();
    }
}


