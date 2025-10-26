package com.saude.poscirurgia.repository;

import com.saude.poscirurgia.model.PlanoAcompanhamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanoAcompanhamentoRepository extends JpaRepository<PlanoAcompanhamento, Long> {
    // Para o médico listar todos os planos de um paciente
    List<PlanoAcompanhamento> findByPacienteId(Long pacienteId);
}