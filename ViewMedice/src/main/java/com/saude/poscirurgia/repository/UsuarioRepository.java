package com.saude.poscirurgia.repository;

import com.saude.poscirurgia.model.Usuario; // <-- CORREÇÃO: Import da classe Usuario
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByLogin(String login);
}