package com.saude.poscirurgia.service;

import com.saude.poscirurgia.model.ImagemPostCirurgia;
import com.saude.poscirurgia.model.Paciente;
import com.saude.poscirurgia.repository.ImagemPostCirurgiaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ImagemService {

    // Valor padrão garante que uploadDir não é nulo.
    // O caminho deve ser configurado no application.properties, mas 'C:/temp_uploads' é o fallback.
    @Value("${app.upload.dir:C:/temp_uploads}")
    private String uploadDir;

    private final ImagemPostCirurgiaRepository imagemRepository;

    public ImagemService(ImagemPostCirurgiaRepository imagemRepository) {
        this.imagemRepository = imagemRepository;

        // CORREÇÃO FINAL DE INFRAESTRUTURA: Removemos a criação automática do diretório
        // para evitar a exceção de permissão do Windows que impedia a inicialização.
        try {
            System.out.println("Diretório de upload configurado: " + Paths.get(uploadDir).toAbsolutePath());
        } catch (Exception e) {
            // Se houver um erro, o servidor ainda deve subir.
            throw new RuntimeException("Erro de inicialização do ImagemService.", e);
        }
    }

    @Transactional
    public ImagemPostCirurgia salvarImagem(MultipartFile arquivo, Paciente paciente, String observacao) throws IOException {

        if (arquivo.isEmpty() || !arquivo.getContentType().startsWith("image/")) {
            throw new IllegalArgumentException("Arquivo inválido. Apenas formatos de imagem são permitidos.");
        }

        String nomeOriginal = StringUtils.cleanPath(arquivo.getOriginalFilename());
        String extensao = StringUtils.getFilenameExtension(nomeOriginal);
        String nomeSeguro = UUID.randomUUID().toString() + "." + extensao;

        Path caminhoDestino = Paths.get(uploadDir + File.separator + nomeSeguro);

        // Verifica se a pasta existe antes de copiar (para lançar exceção clara se o usuário não a criou)
        if (Files.notExists(caminhoDestino.getParent())) {
            throw new IOException("Diretório de upload não encontrado. Crie a pasta manualmente: " + caminhoDestino.getParent().toString());
        }

        Files.copy(arquivo.getInputStream(), caminhoDestino, StandardCopyOption.REPLACE_EXISTING);

        ImagemPostCirurgia novaImagem = new ImagemPostCirurgia();
        novaImagem.setPaciente(paciente);
        novaImagem.setCaminhoArmazenamento(caminhoDestino.toString());
        novaImagem.setDataEnvio(LocalDateTime.now());
        novaImagem.setObservacaoPaciente(observacao);
        novaImagem.setStatusAvaliacao("PENDENTE");

        return imagemRepository.save(novaImagem);
    }

    public Resource carregarImagemComoRecurso(String caminhoArmazenamento) throws MalformedURLException {
        Path arquivoPath = Paths.get(caminhoArmazenamento);
        Resource recurso = new UrlResource(arquivoPath.toUri());

        if (recurso.exists() && recurso.isReadable()) {
            return recurso;
        } else {
            throw new RuntimeException("Arquivo não encontrado no caminho: " + caminhoArmazenamento);
        }
    }
}
