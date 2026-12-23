package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Material;
import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.model.Usuario;
import com.stockhub.repository.DepositoRepository;
import com.stockhub.repository.MaterialRepository;
import com.stockhub.repository.MovimentacaoRepository;
import com.stockhub.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaidaMovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final MaterialRepository materialRepository;
    private final DepositoRepository depositoRepository;
    private final UsuarioRepository usuarioRepository;

    public SaidaMovimentacaoService(MovimentacaoRepository movimentacaoRepository,
                                  MaterialRepository materialRepository,
                                  DepositoRepository depositoRepository,
                                  UsuarioRepository usuarioRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.materialRepository = materialRepository;
        this.depositoRepository = depositoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public MovimentacaoDTO registrarSaida(MovimentacaoDTO dto) {
        if (dto.getMaterialId() == null) {
            throw new IllegalArgumentException("O ID do material é obrigatório");
        }
        if (dto.getDepositoId() == null) {
            throw new IllegalArgumentException("O ID do depósito é obrigatório");
        }
        if (dto.getQuantidade() == null || dto.getQuantidade().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }

        // Bloqueio pessimista para concorrência e integridade do saldo
        Material material = materialRepository.findByIdWithLock(dto.getMaterialId())
                .orElseThrow(() -> new RuntimeException("Material não encontrado com ID: " + dto.getMaterialId()));

        Deposito deposito = depositoRepository.findById(dto.getDepositoId())
                .orElseThrow(() -> new RuntimeException("Depósito não encontrado com ID: " + dto.getDepositoId()));

        // Validar saldo em estoque atualizado na transação bloqueada
        BigDecimal totalEntradas = movimentacaoRepository.findByDepositoId(deposito.getId()).stream()
                .filter(m -> m.getMaterial().getId().equals(material.getId()))
                .filter(m -> m.getTipo() == TipoMovimentacao.ENTRADA)
                .map(Movimentacao::getQuantidade)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalSaidas = movimentacaoRepository.findByDepositoId(deposito.getId()).stream()
                .filter(m -> m.getMaterial().getId().equals(material.getId()))
                .filter(m -> m.getTipo() == TipoMovimentacao.SAIDA)
                .map(Movimentacao::getQuantidade)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal saldoAtual = totalEntradas.subtract(totalSaidas);

        if (dto.getQuantidade().compareTo(saldoAtual) > 0) {
            throw new RuntimeException("Estoque insuficiente para a saída. Saldo atual no depósito: " + saldoAtual);
        }

        // Identificação do usuário responsável (Auditoria)
        String username = "sistema";
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            username = auth.getName();
        }

        Movimentacao mov = new Movimentacao();
        mov.setTipo(TipoMovimentacao.SAIDA);
        mov.setMaterial(material);
        mov.setDeposito(deposito);
        mov.setQuantidade(dto.getQuantidade());
        mov.setPrecoUnitario(dto.getPrecoUnitario() != null ? dto.getPrecoUnitario() : material.getPrecoUnitario());
        mov.setNotaFiscal(dto.getNotaFiscal());
        mov.setFornecedorOuDestino(dto.getFornecedorOuDestino());
        mov.setObservacoes(dto.getObservacoes());
        mov.setResponsavel(username);

        Movimentacao salva = movimentacaoRepository.save(mov);
        return toDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoDTO> listarSaidas() {
        return movimentacaoRepository.findByTipo(TipoMovimentacao.SAIDA).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MovimentacaoDTO buscarPorId(Long id) {
        Movimentacao mov = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimentação de saída não encontrada com ID: " + id));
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
        dto.setResponsavel(m.getResponsavel());
        return dto;
    }
}
