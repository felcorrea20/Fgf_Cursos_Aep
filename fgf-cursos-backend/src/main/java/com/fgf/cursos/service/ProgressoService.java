package com.fgf.cursos.service;

import com.fgf.cursos.model.Progresso;
import com.fgf.cursos.repository.ProgressoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProgressoService {

    @Autowired
    private ProgressoRepository progressoRepository;

    // Buscar progresso de um usuário
    public List<Progresso> buscarPorUsuario(Long usuarioId) {
        return progressoRepository.findByUsuarioId(usuarioId);
    }

    // Marcar módulo como concluído
    public Progresso marcarComoConcluido(Long usuarioId, Long moduloId) {
        Optional<Progresso> progressoExistente =
                progressoRepository.findByUsuarioIdAndModuloId(usuarioId, moduloId);

        if (progressoExistente.isPresent()) {
            Progresso progresso = progressoExistente.get();
            progresso.setConcluido(true);
            progresso.setDataConclusao(LocalDateTime.now());
            return progressoRepository.save(progresso);
        } else {
            // Criar novo progresso
            Progresso novoProgresso = new Progresso();
            novoProgresso.setConcluido(true);
            novoProgresso.setDataConclusao(LocalDateTime.now());
            return progressoRepository.save(novoProgresso);
        }
    }

    // Verificar se módulo está concluído
    public boolean isModuloConcluido(Long usuarioId, Long moduloId) {
        return progressoRepository.findByUsuarioIdAndModuloId(usuarioId, moduloId)
                .map(Progresso::getConcluido)
                .orElse(false);
    }
}