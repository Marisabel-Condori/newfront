package com.gestor.repository.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "GSVNT_ALTAS_AGRUPADAS")
public class AltaAgrupadaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAlta;
 
    @Column(name = "REGIONAL", length=20)
    private String regional;
 
    @Column(name = "GESTOR", length = 100)
    private String gestor;
 
    @Column(name = "COMBO_PLAY", length = 20)
    private String combo_play;
 
    @Column(name = "2024-08")
    private Long Mes202408;
    
    @Column(name = "2024-09")
    private Long Mes202409;

    @Column(name = "2024-10")
    private Long Mes202410;
    
    @Column(name = "2024-11")
    private Long Mes202411;

    @Column(name = "2024-12")
    private Long Mes202412;
    
    @Column(name = "2025-01")
    private Long Mes202501;

    @Column(name = "2025-02")
    private Long Mes202502;
    
    @Column(name = "2025-03")
    private Long Mes202503;

    @Column(name = "2025-04")
    private Long Mes202504;
    
    @Column(name = "2025-05")
    private Long Mes202505;

    @Column(name = "2025-06")
    private Long Mes202506;
    
    @Column(name = "2025-07")
    private Long Mes202507;

    @Column(name = "2025-08")
    private Long Mes202508;
    
    @Column(name = "2025-09")
    private Long Mes202509;

    @Column(name = "2025-10")
    private Long Mes202510;

    @Column(name = "TOTAL")
    private Long total;

}
