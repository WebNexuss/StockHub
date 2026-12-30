package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RelatorioMovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;

    public RelatorioMovimentacaoService(MovimentacaoRepository movimentacaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> gerarRelatorioPorPeriodo(LocalDateTime inicio, LocalDateTime fim, TipoMovimentacao tipo) {
        List<Movimentacao> movimentacoes;
        if (tipo != null) {
            movimentacoes = movimentacaoRepository.findByTipoAndPeriodo(tipo, inicio, fim);
        } else {
            movimentacoes = movimentacaoRepository.findByPeriodo(inicio, fim);
        }

        return movimentacoes.stream().map(this::toDTO).collect(Collectors.toList());
    }

    private MovimentacaoDTO toDTO(Movimentacao m) {
        MovimentacaoDTO dto = new MovimentacaoDTO();
        dto.setId(m.getId());
        dto.setTipo(m.getTipo().name());
        if (m.getMaterial() != null) {
            dto.setMaterialId(m.getMaterial().getId());
            dto.setMaterialNome(m.getMaterial().getNome());
        }
        if (m.getDeposito() != null) {
            dto.setDepositoId(m.getDeposito().getId());
            dto.setDepositoNome(m.getDeposito().getNome());
        }
        dto.setQuantidade(m.getQuantidade());
        dto.setPrecoUnitario(m.getPrecoUnitario());
        dto.setNotaFiscal(m.getNotaFiscal());
        dto.setFornecedorOuDestino(m.getFornecedorOuDestino());
        dto.setObservacoes(m.getObservacoes());
        dto.setDataMovimentacao(m.getDataMovimentacao());
        dto.setResponsavel(m.getResponsavel());
        return dto;
    }
}
