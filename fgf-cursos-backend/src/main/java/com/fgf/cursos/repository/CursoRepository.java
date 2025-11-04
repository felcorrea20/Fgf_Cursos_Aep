package com.fgf.cursos.repository;

import com.fgf.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, String> {

    // Buscar cursos por nível
    List<Curso> findByLevel(String level);

    // Buscar cursos por título (contém)
    List<Curso> findByTituloContainingIgnoreCase(String titulo);
}