package com.saude.poscirurgia.repository;

import com.saude.poscirurgia.model.ItemChecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ItemChecklistRepository extends JpaRepository<ItemChecklist, Long> {
    // Para o paciente visualizar os itens do seu plano ativo
    List<ItemChecklist> findByPlanoAcompanhamentoId(Long planoId);
}