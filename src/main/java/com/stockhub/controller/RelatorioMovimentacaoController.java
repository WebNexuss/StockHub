package com.stockhub.controller;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.service.RelatorioMovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios/movimentacoes")
@Tag(name = "Relatórios de Movimentação", description = "Geração de relatórios de entrada e saída de materiais por período")
public class RelatorioMovimentacaoController {

    private final RelatorioMovimentacaoService relatorioService;

    public RelatorioMovimentacaoController(RelatorioMovimentacaoService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ALMOXARIFE', 'GESTOR')")
    @Operation(summary = "Gerar relatório de movimentações por período e opcionalmente por tipo")
    public ResponseEntity<List<MovimentacaoDTO>> gerarRelatorio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim,
            @RequestParam(required = false) TipoMovimentacao tipo) {
        List<MovimentacaoDTO> relatorio = relatorioService.gerarRelatorioPorPeriodo(inicio, fim, tipo);
        return ResponseEntity.ok(relatorio);
    }
}
