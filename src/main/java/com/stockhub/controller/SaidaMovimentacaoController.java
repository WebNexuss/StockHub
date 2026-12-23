package com.stockhub.controller;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.service.SaidaMovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes/saidas")
@Tag(name = "Saída de Materiais", description = "Registro e consulta de saídas de materiais do estoque com validação de saldo")
public class SaidaMovimentacaoController {

    private final SaidaMovimentacaoService saidaMovimentacaoService;

    public SaidaMovimentacaoController(SaidaMovimentacaoService saidaMovimentacaoService) {
        this.saidaMovimentacaoService = saidaMovimentacaoService;
    }

    @PostMapping
    @Operation(summary = "Registrar saída de materiais")
    public ResponseEntity<MovimentacaoDTO> registrarSaida(@Valid @RequestBody MovimentacaoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(saidaMovimentacaoService.registrarSaida(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas as saídas registradas")
    public ResponseEntity<List<MovimentacaoDTO>> listarSaidas() {
        return ResponseEntity.ok(saidaMovimentacaoService.listarSaidas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar saída por ID")
    public ResponseEntity<MovimentacaoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(saidaMovimentacaoService.buscarPorId(id));
    }
}
