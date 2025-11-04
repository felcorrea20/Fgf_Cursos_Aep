package com.fgf.cursos.repository;

import com.fgf.cursos.model.Modulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ModuloRepository extends JpaRepository<Modulo, Long> {

    // Buscar todos os módulos de um curso (ordenados)
    List<Modulo> findByCursoIdOrderByOrdemAsc(String cursoId);
}