package com.gestor.controller.adelanto;

import com.gestor.controller.dto.AdelantoDTO;
import com.gestor.service.adelanto.AdelantoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/listaAdelanto")
@CrossOrigin(origins = "http://192.168.85.32:4200/") 
public class AdelantoController {

    @Autowired
    private AdelantoService adelantoService;
    
    @GetMapping()
    public List<AdelantoDTO> obtenerListaAdelanto(){
        return this.adelantoService.obtenerListaAdelanto()
            .stream().map(adelanto -> {
            AdelantoDTO adelantoDTO = new AdelantoDTO();
            adelantoDTO.setCantidad(adelanto.getCantidad());
            adelantoDTO.setComisionNueva(adelanto.getComisionNueva());
            adelantoDTO.setMonto(adelanto.getMonto());
            adelantoDTO.setPenalizacion(adelanto.getPenalizacion());
            adelantoDTO.setRegional(adelanto.getRegional());
            return adelantoDTO;
        }).toList();
    }
}