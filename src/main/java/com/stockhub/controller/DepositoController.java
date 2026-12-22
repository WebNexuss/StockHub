package com.stockhub.controller;

import com.stockhub.dto.DepositoDTO;
import com.stockhub.service.DepositoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/depositos")
@Tag(name = "Depósitos", description = "Gerenciamento de Depósitos das Obras")
public class DepositoController {

    private final DepositoService depositoService;

    public DepositoController(DepositoService depositoService) {
        this.depositoService = depositoService;
    }

    @PostMapping
    @Operation(summary = "Criar novo depósito")
    public ResponseEntity<DepositoDTO> criar(@Valid @RequestBody DepositoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(depositoService.criar(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todos os depósitos")
    public ResponseEntity<List<DepositoDTO>> listarTodos() {
        return ResponseEntity.ok(depositoService.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar depósito por ID")
    public ResponseEntity<DepositoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(depositoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar depósito")
    public ResponseEntity<DepositoDTO> atualizar(@PathVariable Long id, @Valid @RequestBody DepositoDTO dto) {
        return ResponseEntity.ok(depositoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir depósito")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        depositoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
