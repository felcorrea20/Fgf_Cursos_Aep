package com.fgf.cursos.controller;

import com.fgf.cursos.model.Curso;
import com.fgf.cursos.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "http://localhost:3000")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // GET /api/cursos - Listar todos os cursos
    @GetMapping
    public ResponseEntity<List<Curso>> listarTodos() {
        return ResponseEntity.ok(cursoService.listarTodos());
    }

    // GET /api/cursos/{id} - Buscar curso por ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable String id) {
        return cursoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/cursos/nivel/{level} - Buscar por nível
    @GetMapping("/nivel/{level}")
    public ResponseEntity<List<Curso>> buscarPorNivel(@PathVariable String level) {
        return ResponseEntity.ok(cursoService.buscarPorNivel(level));
    }

    // POST /api/cursos - Criar curso
    @PostMapping
    public ResponseEntity<Curso> criar(@RequestBody Curso curso) {
        return ResponseEntity.ok(cursoService.criar(curso));
    }

    // PUT /api/cursos/{id} - Atualizar curso
    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizar(
            @PathVariable String id,
            @RequestBody Curso curso
    ) {
        return ResponseEntity.ok(cursoService.atualizar(id, curso));
    }

    // DELETE /api/cursos/{id} - Deletar curso
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        cursoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}