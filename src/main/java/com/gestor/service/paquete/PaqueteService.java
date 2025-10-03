package com.gestor.service.paquete;

import com.gestor.repository.repo.paquete.PaqueteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaqueteService {

    @Autowired
    private PaqueteRepository paqueteRepository;

    public List<String> listaNegocios() {
        return this.paqueteRepository.listaNegocios();
    }

    public List<String> listaComboplay(String negocio) {
        return this.paqueteRepository.listaComboplay(negocio);
    }

    //Tener metodos para hacer el mapeo de las peticiones
}
