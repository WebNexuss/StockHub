package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Material;
import com.stockhub.model.Movimentacao;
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

public class IntegridadeEstoqueTest {

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @Mock
    private MaterialRepository materialRepository;

    @Mock
    private DepositoRepository depositoRepository;

    @InjectMocks
    private MovimentacaoService movimentacaoService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testIntegridadeQuantidadePositiva() {
        Material material = new Material();
        material.setId(1L);
        material.setNome("Cimento");
        material.setPrecoUnitario(new BigDecimal("35.00"));

        Deposito deposito = new Deposito();
        deposito.setId(1L);
        deposito.setNome("Depósito Central");

        when(materialRepository.findById(1L)).thenReturn(Optional.of(material));
        when(depositoRepository.findById(1L)).thenReturn(Optional.of(deposito));
        when(movimentacaoRepository.save(any(Movimentacao.class))).thenAnswer(inv -> {
            Movimentacao m = inv.getArgument(0);
            m.setId(100L);
            return m;
        });

        MovimentacaoDTO dto = new MovimentacaoDTO();
        dto.setMaterialId(1L);
        dto.setDepositoId(1L);
        dto.setQuantidade(new BigDecimal("50.00"));

        MovimentacaoDTO resultado = movimentacaoService.registrarEntrada(dto);

        assertNotNull(resultado);
        assertEquals(new BigDecimal("50.00"), resultado.getQuantidade());
        assertEquals("ENTRADA", resultado.getTipo());
    }

    @Test
    public void testQuantidadeInvalidaLancaExcecao() {
        MovimentacaoDTO dto = new MovimentacaoDTO();
        dto.setMaterialId(1L);
        dto.setDepositoId(1L);
        dto.setQuantidade(BigDecimal.ZERO);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            movimentacaoService.registrarEntrada(dto);
        });

        assertEquals("A quantidade deve ser maior que zero", exception.getMessage());
    }
}
