package com.gestor.controller.regional;

import com.gestor.service.regional.RegionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/regional")
@CrossOrigin(origins = "http://192.168.85.32:4200/")
public class RegionalController {

    @Autowired
    private RegionalService regionalService;

    @GetMapping("/listaRegionales")
    public List<String> listaDeRegionales() {
        return this.regionalService.listaDeRegionales();
    }
}
