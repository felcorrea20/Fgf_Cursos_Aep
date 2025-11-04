package com.fgf.cursos.repository;

import com.fgf.cursos.model.Progresso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressoRepository extends JpaRepository<Progresso, Long> {

    // Buscar progresso de um usuário em um módulo específico
    Optional<Progresso> findByUsuarioIdAndModuloId(Long usuarioId, Long moduloId);

    // Buscar todo o progresso de um usuário
    List<Progresso> findByUsuarioId(Long usuarioId);

    // Buscar módulos concluídos de um usuário
    List<Progresso> findByUsuarioIdAndConcluidoTrue(Long usuarioId);
}