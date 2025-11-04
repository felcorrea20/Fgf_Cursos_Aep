package com.fgf.cursos.controller;

import com.fgf.cursos.model.Modulo;
import com.fgf.cursos.service.ModuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modulos")
@CrossOrigin(origins = "http://localhost:3000")
public class ModuloController {

    @Autowired
    private ModuloService moduloService;

    // GET /api/modulos/curso/{cursoId} - Listar módulos de um curso
    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<Modulo>> listarPorCurso(@PathVariable String cursoId) {
        return ResponseEntity.ok(moduloService.listarPorCurso(cursoId));
    }

    // GET /api/modulos/{id} - Buscar módulo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Modulo> buscarPorId(@PathVariable Long id) {
        return moduloService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/modulos - Criar módulo
    @PostMapping
    public ResponseEntity<Modulo> criar(@RequestBody Modulo modulo) {
        return ResponseEntity.ok(moduloService.criar(modulo));
    }

    // PUT /api/modulos/{id} - Atualizar módulo
    @PutMapping("/{id}")
    public ResponseEntity<Modulo> atualizar(
            @PathVariable Long id,
            @RequestBody Modulo modulo
    ) {
        return ResponseEntity.ok(moduloService.atualizar(id, modulo));
    }

    // DELETE /api/modulos/{id} - Deletar módulo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        moduloService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}