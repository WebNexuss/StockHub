package com.stockhub.controller;

import com.stockhub.dto.ObraDTO;
import com.stockhub.service.ObraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/obras")
@Tag(name = "Obras", description = "Gerenciamento de Canteiros de Obras")
public class ObraController {

    private final ObraService obraService;

    public ObraController(ObraService obraService) {
        this.obraService = obraService;
    }

    @PostMapping
    @Operation(summary = "Criar nova obra")
    public ResponseEntity<ObraDTO> criar(@Valid @RequestBody ObraDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(obraService.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas as obras")
    public ResponseEntity<List<ObraDTO>> listarTodas() {
        return ResponseEntity.ok(obraService.listarTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar obra por ID")
    public ResponseEntity<ObraDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(obraService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar obra")
    public ResponseEntity<ObraDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ObraDTO dto) {
        return ResponseEntity.ok(obraService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir obra")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        obraService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
