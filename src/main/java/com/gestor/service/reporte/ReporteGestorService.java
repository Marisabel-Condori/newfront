package com.gestor.service.reporte;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestor.repository.repo.reporte.ReporteGestorRepository;
import com.gestor.service.dto.ReporteGestorDTO;

@Service
public class ReporteGestorService {

    @Autowired
    private ReporteGestorRepository reportegestorRepository;

    // Servicio para obtener el resumen por regional y negocio
    public List<ReporteGestorDTO> resumenPorRegionalNegocio(String fechaInicio, String fechaFin, List<String> listanegocios, List<String> listaregionales, List<String> listacanalventas, String negocios, String regionales, String canalventas) {
        List<Object[]> resultados = reportegestorRepository.resumenPorRegionalNegocio(fechaInicio, fechaFin, listanegocios, listaregionales, listacanalventas, negocios, regionales, canalventas);
        return resultados.stream().map(obj ->
                new ReporteGestorDTO(
                        (String) obj[0], // regional
                        null,   // descripcion (no viene en este query)
                        (String) obj[1], // negocio
                        (String) obj[2], // canalventa
                        obj[3] != null ? ((Number) obj[3]).longValue() : 0L, // total_negocio
                        obj[4] != null ? ((Number) obj[4]).doubleValue() : 0.0 // total_tarifa
                )
        ).collect(Collectors.toList());
    }
    // Servicio para obtener el reporte por regional, negocio y servicio
    public List<ReporteGestorDTO> consultaRegionalServicio(String fechaInicio, String fechaFin, List<String> listaregionales, List<String> listanegocios, List<String> listaservicios, String regionales, String negocios, String servicios) {
        List<Object[]> resultados = reportegestorRepository.consultaRegionalServicio(fechaInicio, fechaFin, listaregionales, listanegocios, listaservicios, regionales, negocios, servicios);
        return resultados.stream().map(obj ->
                new ReporteGestorDTO(
                        (String) obj[0], // servicio
                        (String) obj[1], // regional
                        (String) obj[2], // negocio
                        (String) obj[3], // canalVenta
                        obj[4] != null ? ((Number) obj[4]).longValue() : 0L, // total_servicio
                        obj[5] != null ? ((Number) obj[5]).doubleValue() : 0.0 // total_tarifa
                )
        ).collect(Collectors.toList());
    }
}