package com.gestor.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GestorDTO {
    private Long id;
    private String regional;
    private String gestor;
    private Long cuenta;
    private String nombre_cliente;
    private Long instancia_ftt;
    private Long instancia;
    private String descripcion;
    private String negocio;
    private Long tarifa;
    private String fecha_instalacion;
    private String fecha_solicitud;

}






























