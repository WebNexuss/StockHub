package com.stockhub.repository;

import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    List<Movimentacao> findByTipo(TipoMovimentacao tipo);
    List<Movimentacao> findByDepositoId(Long depositoId);
    List<Movimentacao> findByMaterialId(Long materialId);
}
