package com.stockhub.controller;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.service.HistoricoMovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes/historico")
@Tag(name = "Histórico de Movimentações", description = "Consulta e filtragem do histórico completo de entradas e saídas de materiais")
public class HistoricoMovimentacaoController {

    private final HistoricoMovimentacaoService historicoMovimentacaoService;

    public HistoricoMovimentacaoController(HistoricoMovimentacaoService historicoMovimentacaoService) {
        this.historicoMovimentacaoService = historicoMovimentacaoService;
    }

    @GetMapping
    @Operation(summary = "Listar histórico completo de movimentações")
    public ResponseEntity<List<MovimentacaoDTO>> listarTodas() {
        return ResponseEntity.ok(historicoMovimentacaoService.listarTodas());
    }

    @GetMapping("/deposito/{depositoId}")
    @Operation(summary = "Filtrar histórico por depósito")
    public ResponseEntity<List<MovimentacaoDTO>> filtrarPorDeposito(@PathVariable Long depositoId) {
        return ResponseEntity.ok(historicoMovimentacaoService.filtrarPorDeposito(depositoId));
    }

    @GetMapping("/material/{materialId}")
    @Operation(summary = "Filtrar histórico por material")
    public ResponseEntity<List<MovimentacaoDTO>> filtrarPorMaterial(@PathVariable Long materialId) {
        return ResponseEntity.ok(historicoMovimentacaoService.filtrarPorMaterial(materialId));
    }

    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Filtrar histórico por tipo (ENTRADA ou SAIDA)")
    public ResponseEntity<List<MovimentacaoDTO>> filtrarPorTipo(@PathVariable String tipo) {
        return ResponseEntity.ok(historicoMovimentacaoService.filtrarPorTipo(tipo));
    }
}
