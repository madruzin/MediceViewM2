package com.saude.poscirurgia.initializer;

import com.saude.poscirurgia.model.Paciente;
import com.saude.poscirurgia.model.Usuario;
import com.saude.poscirurgia.model.enums.Perfil;
import com.saude.poscirurgia.repository.PacienteRepository;
import com.saude.poscirurgia.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
// Importação de LocalDate e outros imports necessários
import java.time.LocalDate;

// CLASSE AGORA É INATIVA, SEM INTERFACE DE EXECUÇÃO E SEM @Component
public class DataInitializer {

    // Repositórios injetados (podem ser usados manualmente se o método run for chamado)
    private final UsuarioRepository usuarioRepository;
    private final PacienteRepository pacienteRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, PacienteRepository pacienteRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.pacienteRepository = pacienteRepository; // <-- CORREÇÃO APLICADA: Atribuindo PacienteRepository a PacienteRepository
        this.passwordEncoder = passwordEncoder;
    }

    // Este método não é mais obrigatório nem executado automaticamente, mas contém a lógica de criação de dados
    public void criarDadosIniciais() {
        try {
            // Verifica se já existem usuários para evitar duplicação
            if (usuarioRepository.findByLogin("medico1").isEmpty()) {

                // 1. CRIAÇÃO DO USUÁRIO MÉDICO
                Usuario medico = new Usuario();
                medico.setLogin("medico1");
                medico.setSenhaHash(passwordEncoder.encode("12345"));
                medico.setPerfil(Perfil.MEDICO);
                usuarioRepository.save(medico);

                System.out.println("Usuário Médico criado: medico1 / Senha: 12345");
            }

            if (usuarioRepository.findByLogin("paciente1").isEmpty()) {

                // 2. CRIAÇÃO DO USUÁRIO PACIENTE
                Usuario usuarioPaciente = new Usuario();
                usuarioPaciente.setLogin("paciente1");
                usuarioPaciente.setSenhaHash(passwordEncoder.encode("54321"));
                usuarioPaciente.setPerfil(Perfil.PACIENTE);
                usuarioRepository.save(usuarioPaciente);

                // 3. CRIAÇÃO DA ENTIDADE PACIENTE E LIGAÇÃO COM O USUÁRIO
                Paciente paciente = new Paciente();
                paciente.setNome("Maria Silva");
                paciente.setCpf("11122233344");
                paciente.setDataNascimento(LocalDate.of(1990, 5, 15));
                paciente.setUsuario(usuarioPaciente);
                pacienteRepository.save(paciente);

                System.out.println("Usuário Paciente criado: paciente1 / Senha: 54321");
            }
        } catch (Exception e) {
            System.err.println("Erro ao criar dados iniciais: " + e.getMessage());
        }
    }
}
