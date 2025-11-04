package com.fgf.cursos.controller;

import com.fgf.cursos.model.Progresso;
import com.fgf.cursos.service.ProgressoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/progresso")
@CrossOrigin(origins = "http://localhost:3000")
public class ProgressoController {

    @Autowired
    private ProgressoService progressoService;

    // GET /api/progresso/usuario/{usuarioId} - Buscar progresso do usuário
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Progresso>> buscarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(progressoService.buscarPorUsuario(usuarioId));
    }

    // POST /api/progresso/concluir - Marcar módulo como concluído
    @PostMapping("/concluir")
    public ResponseEntity<Progresso> marcarComoConcluido(
            @RequestParam Long usuarioId,
            @RequestParam Long moduloId
    ) {
        return ResponseEntity.ok(
                progressoService.marcarComoConcluido(usuarioId, moduloId)
        );
    }

    // GET /api/progresso/verificar - Verificar se módulo está concluído
    @GetMapping("/verificar")
    public ResponseEntity<Boolean> verificarConclusao(
            @RequestParam Long usuarioId,
            @RequestParam Long moduloId
    ) {
        return ResponseEntity.ok(
                progressoService.isModuloConcluido(usuarioId, moduloId)
        );
    }
}