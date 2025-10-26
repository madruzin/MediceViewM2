package com.saude.poscirurgia.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Table(name = "imagens_post_cirurgia") @Data
public class ImagemPostCirurgia {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    @Column(nullable = false)
    private LocalDateTime dataEnvio;

    @Column(nullable = false)
    private String caminhoArmazenamento;

    @Column(columnDefinition = "TEXT")
    private String observacaoPaciente;

    @Column(columnDefinition = "TEXT")
    private String avaliacaoMedica;

    private String statusAvaliacao;
}