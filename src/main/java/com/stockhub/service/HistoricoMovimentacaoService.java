package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoricoMovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;

    public HistoricoMovimentacaoService(MovimentacaoRepository movimentacaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> listarTodas() {
        return movimentacaoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> filtrarPorDeposito(Long depositoId) {
        return movimentacaoRepository.findByDepositoId(depositoId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> filtrarPorMaterial(Long materialId) {
        return movimentacaoRepository.findByMaterialId(materialId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> filtrarPorTipo(String tipoStr) {
        TipoMovimentacao tipo = TipoMovimentacao.valueOf(tipoStr.toUpperCase());
        return movimentacaoRepository.findByTipo(tipo).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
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
        return dto;
    }
}
