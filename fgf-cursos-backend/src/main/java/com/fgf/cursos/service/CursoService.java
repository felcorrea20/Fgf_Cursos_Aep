package com.fgf.cursos.service;

import com.fgf.cursos.model.Curso;
import com.fgf.cursos.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    // Listar todos os cursos
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    // Buscar curso por ID
    public Optional<Curso> buscarPorId(String id) {
        return cursoRepository.findById(id);
    }

    // Buscar cursos por nível
    public List<Curso> buscarPorNivel(String level) {
        return cursoRepository.findByLevel(level);
    }

    // Criar curso
    public Curso criar(Curso curso) {
        return cursoRepository.save(curso);
    }

    // Atualizar curso
    public Curso atualizar(String id, Curso cursoAtualizado) {
        return cursoRepository.findById(id)
                .map(curso -> {
                    curso.setTitulo(cursoAtualizado.getTitulo());
                    curso.setDescricao(cursoAtualizado.getDescricao());
                    curso.setDuracao(cursoAtualizado.getDuracao());
                    curso.setLevel(cursoAtualizado.getLevel());
                    return cursoRepository.save(curso);
                })
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
    }

    // Deletar curso
    public void deletar(String id) {
        cursoRepository.deleteById(id);
    }
}