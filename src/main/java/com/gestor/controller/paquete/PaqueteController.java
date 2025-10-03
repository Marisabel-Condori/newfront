package com.gestor.controller.paquete;

import com.gestor.service.paquete.PaqueteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paquete")
@CrossOrigin(origins = "http://192.168.85.32:4200/")
public class PaqueteController {

    @Autowired
    private PaqueteService paqueteService;

    //Lista de negocios
    @GetMapping("/listaNegocios")
    public List<String> listaNegocios() {
        //Este metodo lo hago por temas de tiempo, pero conforme a
        // los servicios crezcan pues hacer un Pageable, lo cual no creo de antemano
        return this.paqueteService.listaNegocios();
    }

    //Lista de ComboPlay por negocio ingresado
    @GetMapping("/listaComboplay/{negocio}")
    public List<String> listaComboplay(@PathVariable String negocio) {
        return this.paqueteService.listaComboplay(negocio);
    }
}
