package com.stockhub.controller;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.service.MovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes/entradas")
@Tag(name = "Entrada de Materiais", description = "Registro e consulta de entradas de materiais no estoque")
public class EntradaMovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public EntradaMovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping
    @Operation(summary = "Registrar entrada de materiais")
    public ResponseEntity<MovimentacaoDTO> registrarEntrada(@Valid @RequestBody MovimentacaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimentacaoService.registrarEntrada(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas as entradas registradas")
    public ResponseEntity<List<MovimentacaoDTO>> listarEntradas() {
        return ResponseEntity.ok(movimentacaoService.listarEntradas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar entrada por ID")
    public ResponseEntity<MovimentacaoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(movimentacaoService.buscarPorId(id));
    }
}
