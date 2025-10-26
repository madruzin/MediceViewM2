package com.saude.poscirurgia.service;

import com.saude.poscirurgia.model.ItemChecklist;
import com.saude.poscirurgia.model.PlanoAcompanhamento;
import com.saude.poscirurgia.repository.ItemChecklistRepository;
import com.saude.poscirurgia.repository.PlanoAcompanhamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChecklistService {

    private final PlanoAcompanhamentoRepository planoRepository;
    private final ItemChecklistRepository itemRepository;

    public ChecklistService(PlanoAcompanhamentoRepository planoRepository, ItemChecklistRepository itemRepository) {
        this.planoRepository = planoRepository;
        this.itemRepository = itemRepository;
    }

    // 1. MÉTODO FALTANTE (Requerido pelo MedicoController)
    @Transactional
    public PlanoAcompanhamento criarPlano(PlanoAcompanhamento plano) {
        // Lógica de validação pode ser adicionada aqui
        return planoRepository.save(plano);
    }

    // 2. MÉTODO FALTANTE (Requerido pelo MedicoController)
    @Transactional
    public ItemChecklist adicionarItemAoPlano(Long planoId, ItemChecklist item) {
        PlanoAcompanhamento plano = planoRepository.findById(planoId)
                .orElseThrow(() -> new RuntimeException("Plano não encontrado."));

        // Liga o item ao plano e define o status inicial
        item.setPlanoAcompanhamento(plano);
        item.setConcluido(false);

        return itemRepository.save(item);
    }

    // 3. MÉTODO FALTANTE (Requerido pelo MedicoController)
    public List<PlanoAcompanhamento> buscarPlanosPorPaciente(Long pacienteId) {
        return planoRepository.findByPacienteId(pacienteId);
    }

    // --- Métodos do Paciente ---

    public List<ItemChecklist> buscarItensDoPlanoAtivo(Long planoId) {
        return itemRepository.findByPlanoAcompanhamentoId(planoId);
    }

    @Transactional
    public ItemChecklist alternarStatusItem(Long itemId) {
        ItemChecklist item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item de checklist não encontrado."));

        item.setConcluido(!item.isConcluido());
        return itemRepository.save(item);
    }
}