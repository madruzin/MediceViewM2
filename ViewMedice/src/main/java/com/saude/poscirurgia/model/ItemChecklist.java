package com.saude.poscirurgia.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "itens_checklist")
@Data
public class ItemChecklist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plano_id", nullable = false)
    private PlanoAcompanhamento planoAcompanhamento;

    private String descricao; // "Tomar 1 comprimido de X às 8h"
    private String frequencia; // Ex: "Diário", "3x por semana", "2x ao dia"
    private boolean obrigatorio;
    private boolean concluido; // Status atualizado pelo paciente
}