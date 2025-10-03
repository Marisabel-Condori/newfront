package com.gestor.service.dto;

public record ReporteGestorDTO(
        String regional,
        String servicio,
        String negocio,
        String canalventa,
        Long totalServicio,
        Double totalTarifa
) {}
