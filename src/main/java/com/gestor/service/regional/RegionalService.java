package com.gestor.service.regional;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegionalService {

    public List<String> listaDeRegionales() {
        return List.of(
                "LA PAZ",
                "ORURO",
                "COCHABAMBA",
                "POTOSI",
                "CHUQUISACA",
                "BENI",
                "PANDO",
                "SANTA CRUZ",
                "TARIJA"
        );
    }
}
