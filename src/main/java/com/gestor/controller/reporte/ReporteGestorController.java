package com.gestor.controller.reporte;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gestor.service.dto.ReporteGestorDTO;
import com.gestor.service.reporte.ReporteGestorService;

@RestController
@RequestMapping("/reporteGestor")
@CrossOrigin(origins = "http://192.168.85.32:4200/")
public class ReporteGestorController {

    @Autowired
    private ReporteGestorService reporteGestorService;

    @GetMapping("/regional-negocio")
    public List<ReporteGestorDTO> resumenPorRegionalNegocio(
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin,
            @RequestParam(required = false) String negocios,
            @RequestParam(required = false) String regionales,
            @RequestParam(required = false) String canalVentas) {

        List<String> listaNegocios = (negocios != null && !negocios.isEmpty())? Arrays.asList(negocios.split(",")): null;
        List<String> listaRegionales = (regionales != null && !regionales.isEmpty())? Arrays.asList(regionales.split(",")): null;
        List<String> listaCanalVentas = (canalVentas != null && !canalVentas.isEmpty())? Arrays.asList(canalVentas.split(",")): null;
        System.out.println("Canal Ventas: " + canalVentas);
        System.out.println("Lista Canal Ventas: " + listaCanalVentas);
        System.out.println("Negocios: " + negocios);
        System.out.println("Lista Negocios: " + listaNegocios);
        return reporteGestorService.resumenPorRegionalNegocio(fechaInicio, fechaFin, listaNegocios, listaRegionales, listaCanalVentas, negocios, regionales, canalVentas);
    }

    @GetMapping("/regional-servicio")
    public List<ReporteGestorDTO> consultaRegionalServicio(
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin,
            @RequestParam(required = false) String servicios,
            @RequestParam(required = false) String regionales,
            @RequestParam(required = false) String canalVentas) {
        List<String> listaRegionales = (regionales != null && !regionales.isEmpty())? Arrays.asList(regionales.split(",")): null;
        List<String> listaServicios = (servicios != null && !servicios.isEmpty())? Arrays.asList(servicios.split(",")): null;
        List<String> listaCanalVentas = (canalVentas != null && !canalVentas.isEmpty())? Arrays.asList(canalVentas.split(",")): null;

        System.out.println("Canal Ventas: " + canalVentas);
        System.out.println("Lista Canal Ventas: " + listaCanalVentas);
        System.out.println("Regionales: " + regionales);
        System.out.println("Lista Regionales: " + listaRegionales);
        System.out.println("Descripciones: " + servicios);
        System.out.println("Lista Descripciones: " + listaServicios);

        return reporteGestorService.consultaRegionalServicio(fechaInicio, fechaFin, listaServicios, listaRegionales, listaCanalVentas, servicios, regionales, canalVentas);
    }
}
