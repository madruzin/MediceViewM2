package com.saude.poscirurgia.controller;

import com.saude.poscirurgia.model.ItemChecklist;
import com.saude.poscirurgia.model.PlanoAcompanhamento;
import com.saude.poscirurgia.service.ChecklistService;
import com.saude.poscirurgia.service.ImagemService; // Se você usa ImagemService
import com.saude.poscirurgia.repository.ImagemPostCirurgiaRepository; // Se usa Repositories

import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/medico")
public class MedicoController {

    private final ImagemService imagemService;
    private final ImagemPostCirurgiaRepository imagemRepository;
    private final ChecklistService checklistService; // Variável para o novo serviço

    // CONSTRUTOR CORRIGIDO: Injetando todos os serviços e repositórios necessários
    public MedicoController(ImagemService imagemService, ImagemPostCirurgiaRepository imagemRepository, ChecklistService checklistService) {
        this.imagemService = imagemService;
        this.imagemRepository = imagemRepository;
        this.checklistService = checklistService;
    }

    // Endpoint para o Médico CRIAR um novo plano
    @PostMapping("/planos")
    @PreAuthorize("hasAuthority('MEDICO')")
    public ResponseEntity<PlanoAcompanhamento> criarNovoPlano(@RequestBody PlanoAcompanhamento plano) {
        PlanoAcompanhamento novoPlano = checklistService.criarPlano(plano);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPlano);
    }

    // Endpoint para o Médico adicionar um item ao plano
    @PostMapping("/planos/{planoId}/item")
    @PreAuthorize("hasAuthority('MEDICO')")
    public ResponseEntity<ItemChecklist> adicionarItemAoPlano(
            @PathVariable Long planoId,
            @RequestBody ItemChecklist item) {

        ItemChecklist novoItem = checklistService.adicionarItemAoPlano(planoId, item);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoItem);
    }

    // Endpoint para o Médico buscar todos os planos de um paciente
    @GetMapping("/pacientes/{pacienteId}/planos")
    @PreAuthorize("hasAuthority('MEDICO')")
    public ResponseEntity<List<PlanoAcompanhamento>> buscarPlanosPorPaciente(@PathVariable Long pacienteId) {
        List<PlanoAcompanhamento> planos = checklistService.buscarPlanosPorPaciente(pacienteId);
        return ResponseEntity.ok(planos);
    }

    // ... Mantenha o restante dos métodos como visualizarImagem, etc.
}