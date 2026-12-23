package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Material;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.repository.DepositoRepository;
import com.stockhub.repository.MaterialRepository;
import com.stockhub.repository.MovimentacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SaidaMovimentacaoServiceTest {

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @Mock
    private MaterialRepository materialRepository;

    @Mock
    private DepositoRepository depositoRepository;

    @InjectMocks
    private SaidaMovimentacaoService saidaMovimentacaoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaidaComEstoqueInsuficienteRejeitada() {
        Material material = new Material();
        material.setId(1L);
        material.setNome("Cimento");
        material.setPrecoUnitario(new BigDecimal("30.00"));

        Deposito deposito = new Deposito();
        deposito.setId(1L);
        deposito.setNome("Depósito Central");

        when(materialRepository.findByIdWithLock(1L)).thenReturn(Optional.of(material));
        when(depositoRepository.findById(1L)).thenReturn(Optional.of(deposito));
        when(movimentacaoRepository.findByDepositoId(1L)).thenReturn(java.util.Collections.emptyList());

        MovimentacaoDTO dto = new MovimentacaoDTO();
        dto.setMaterialId(1L);
        dto.setDepositoId(1L);
        dto.setQuantidade(new BigDecimal("10.00"));

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            saidaMovimentacaoService.registrarSaida(dto);
        });

        assertTrue(exception.getMessage().contains("Estoque insuficiente"));
    }
}
