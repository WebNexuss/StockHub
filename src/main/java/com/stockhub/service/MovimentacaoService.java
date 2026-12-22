package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Material;
import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.repository.DepositoRepository;
import com.stockhub.repository.MaterialRepository;
import com.stockhub.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final MaterialRepository materialRepository;
    private final DepositoRepository depositoRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository,
                               MaterialRepository materialRepository,
                               DepositoRepository depositoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.materialRepository = materialRepository;
        this.depositoRepository = depositoRepository;
    }

    @Transactional
    public MovimentacaoDTO registrarEntrada(MovimentacaoDTO dto) {
        Material material = materialRepository.findById(dto.getMaterialId())
                .orElseThrow(() -> new RuntimeException("Material não encontrado com ID: " + dto.getMaterialId()));

        Deposito deposito = depositoRepository.findById(dto.getDepositoId())
                .orElseThrow(() -> new RuntimeException("Depósito não encontrado com ID: " + dto.getDepositoId()));

        Movimentacao mov = new Movimentacao();
        mov.setTipo(TipoMovimentacao.ENTRADA);
        mov.setMaterial(material);
        mov.setDeposito(deposito);
        mov.setQuantidade(dto.getQuantidade());
        mov.setPrecoUnitario(dto.getPrecoUnitario());
        mov.setNotaFiscal(dto.getNotaFiscal());
        mov.setFornecedorOuDestino(dto.getFornecedorOuDestino());
        mov.setObservacoes(dto.getObservacoes());

        Movimentacao salva = movimentacaoRepository.save(mov);
        return toDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> listarEntradas() {
        return movimentacaoRepository.findByTipo(TipoMovimentacao.ENTRADA).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MovimentacaoDTO buscarPorId(Long id) {
        Movimentacao mov = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimentação não encontrada com ID: " + id));
        return toDTO(mov);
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
