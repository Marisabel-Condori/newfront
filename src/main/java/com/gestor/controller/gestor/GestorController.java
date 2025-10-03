package com.gestor.controller.gestor;

import com.gestor.controller.dto.AltaAgrupadaDTO;
import com.gestor.controller.dto.GestorDTO;
import com.gestor.controller.dto.GestorListaDTO;
import com.gestor.service.altaAgrupada.AltaAgrupadaService;
import com.gestor.service.gestor.GestorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/gestores")
@CrossOrigin(origins = "http://192.168.85.32:4200/")
public class GestorController {

    @Autowired
    private GestorService gestorService;
    @Autowired
    private AltaAgrupadaService altaAgrupadaService;

    @GetMapping("/buscar")
    public List<GestorDTO> buscarGestor(@RequestParam String nombre) {
        return gestorService.obtenerListaGestor(nombre);
    }

    @GetMapping("/buscarGestores")
    public List<GestorListaDTO> buscarNombreGestor(@RequestParam String nombre) {
        return gestorService.obtenerListaGestorNombre(nombre);
    }

    @GetMapping("/buscarAlta")
    public List<AltaAgrupadaDTO> buscarAltaAgrupada(@RequestParam String nombre) {
        return altaAgrupadaService.obtenerListaAltaAgrupada(nombre);
    }
}
