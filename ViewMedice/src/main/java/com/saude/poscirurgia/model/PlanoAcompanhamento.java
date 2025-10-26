package com.saude.poscirurgia.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "planos_acompanhamento")
@Data
public class PlanoAcompanhamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo; // Ex: "Acompanhamento Cirurgia de Joelho - 6 Semanas"
    private LocalDate dataInicio;
    private LocalDate dataFim;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;

    // Relacionamento 1:N com os itens de checklist
    @OneToMany(mappedBy = "planoAcompanhamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemChecklist> itensChecklist;
}