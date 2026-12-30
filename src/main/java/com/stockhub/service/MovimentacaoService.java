package com.stockhub.service;

import com.stockhub.dto.MovimentacaoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Material;
import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import com.stockhub.repository.DepositoRepository;
import com.stockhub.repository.MaterialRepository;
import com.stockhub.repository.MovimentacaoRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

interface LockedMaterialRepository extends MaterialRepository {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT m FROM Material m WHERE m.id = :id")
    Optional<Material> findByIdWithLock(@Param("id") Long id);
}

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

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public MovimentacaoDTO registrarEntrada(MovimentacaoDTO dto) {
        if (dto.getMaterialId() == null) {
            throw new IllegalArgumentException("O ID do material é obrigatório");
        }
        if (dto.getDepositoId() == null) {
            throw new IllegalArgumentException("O ID do depósito é obrigatório");
        }
        if (dto.getQuantidade() == null || dto.getQuantidade().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }

        Material material = materialRepository.findById(dto.getMaterialId())
                .orElseThrow(() -> new RuntimeException("Material não encontrado com ID: " + dto.getMaterialId()));

        Deposito deposito = depositoRepository.findById(dto.getDepositoId())
                .orElseThrow(() -> new RuntimeException("Depósito não encontrado com ID: " + dto.getDepositoId()));

        String username = "sistema";
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            username = auth.getName();
        }

        Movimentacao mov = new Movimentacao();
        mov.setTipo(TipoMovimentacao.ENTRADA);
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
        dto.setResponsavel(m.getResponsavel());
        return dto;
    }
}
