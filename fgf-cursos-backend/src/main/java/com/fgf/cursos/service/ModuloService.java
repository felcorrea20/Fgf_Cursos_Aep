package com.fgf.cursos.service;

import com.fgf.cursos.model.Modulo;
import com.fgf.cursos.repository.ModuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ModuloService {

    @Autowired
    private ModuloRepository moduloRepository;

    // Listar módulos de um curso
    public List<Modulo> listarPorCurso(String cursoId) {
        return moduloRepository.findByCursoIdOrderByOrdemAsc(cursoId);
    }

    // Buscar módulo por ID
    public Optional<Modulo> buscarPorId(Long id) {
        return moduloRepository.findById(id);
    }

    // Criar módulo
    public Modulo criar(Modulo modulo) {
        return moduloRepository.save(modulo);
    }

    // Atualizar módulo
    public Modulo atualizar(Long id, Modulo moduloAtualizado) {
        return moduloRepository.findById(id)
                .map(modulo -> {
                    modulo.setTitulo(moduloAtualizado.getTitulo());
                    modulo.setDescricao(moduloAtualizado.getDescricao());
                    modulo.setUrlVideo(moduloAtualizado.getUrlVideo());
                    modulo.setOrdem(moduloAtualizado.getOrdem());
                    modulo.setDuracao(moduloAtualizado.getDuracao());
                    return moduloRepository.save(modulo);
                })
                .orElseThrow(() -> new RuntimeException("Módulo não encontrado"));
    }

    // Deletar módulo
    public void deletar(Long id) {
        moduloRepository.deleteById(id);
    }
}