package com.saude.poscirurgia.repository;

import com.saude.poscirurgia.model.ImagemPostCirurgia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ImagemPostCirurgiaRepository extends JpaRepository<ImagemPostCirurgia, Long> {
    List<ImagemPostCirurgia> findByPacienteId(Long pacienteId);
}