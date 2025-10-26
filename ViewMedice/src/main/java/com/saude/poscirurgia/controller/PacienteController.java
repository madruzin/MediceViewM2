package com.saude.poscirurgia.controller;

import com.saude.poscirurgia.model.ItemChecklist;
import com.saude.poscirurgia.model.Paciente;
import com.saude.poscirurgia.repository.PacienteRepository;
import com.saude.poscirurgia.service.ChecklistService;
import com.saude.poscirurgia.service.ImagemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {

    private final ImagemService imagemService;
    private final PacienteRepository pacienteRepository;
    private final ChecklistService checklistService; // Adicionado

    // Construtor completo para injeção de dependência
    public PacienteController(ImagemService imagemService, PacienteRepository pacienteRepository, ChecklistService checklistService) {
        this.imagemService = imagemService;
        this.pacienteRepository = pacienteRepository;
        this.checklistService = checklistService;
    }

    // Endpoint de Upload (Permite upload apenas para o próprio ID do Paciente logado)
    @PostMapping("/{pacienteId}/upload")
    @PreAuthorize("hasAuthority('PACIENTE') and @pacienteRepository.findById(#pacienteId).orElse(null)?.usuario.login == authentication.name")
    public ResponseEntity<String> uploadImagem(
            @PathVariable Long pacienteId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("observacao") String observacao) {

        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente não encontrado."));

        try {
            imagemService.salvarImagem(file, paciente, observacao);
            return ResponseEntity.ok("Imagem enviada para avaliação médica com sucesso.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Falha interna ao realizar o upload.");
        }
    }

    // Endpoint para o Paciente visualizar os itens do seu plano (Corrigido para usar apenas planoId)
    @GetMapping("/planos/{planoId}/itens")
    @PreAuthorize("hasAuthority('PACIENTE')")
    public ResponseEntity<List<ItemChecklist>> buscarItensDoMeuPlano(@PathVariable Long planoId) {

        // A validação de que este plano pertence ao paciente logado deve ser feita no Service
        // A segurança avançada (@PreAuthorize) é complexa e exige um UserDetails customizado.
        // Por agora, o Service fará a verificação de pertencimento.

        List<ItemChecklist> itens = checklistService.buscarItensDoPlanoAtivo(planoId);
        return ResponseEntity.ok(itens);
    }

    // Endpoint para o Paciente marcar uma atividade como concluída/pendente
    @PatchMapping("/checklist/{itemId}/toggle")
    @PreAuthorize("hasAuthority('PACIENTE')") // Permissão de acesso, validação do pertencimento no Service
    public ResponseEntity<ItemChecklist> alternarStatusItem(@PathVariable Long itemId) {

        ItemChecklist itemAtualizado = checklistService.alternarStatusItem(itemId);
        return ResponseEntity.ok(itemAtualizado);
    }
}