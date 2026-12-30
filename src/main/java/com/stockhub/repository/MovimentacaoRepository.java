package com.stockhub.repository;

import com.stockhub.model.Movimentacao;
import com.stockhub.model.TipoMovimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    List<Movimentacao> findByTipo(TipoMovimentacao tipo);
    List<Movimentacao> findByDepositoId(Long depositoId);
    List<Movimentacao> findByMaterialId(Long materialId);

    @Query("SELECT m FROM Movimentacao m WHERE m.dataMovimentacao BETWEEN :inicio AND :fim")
    List<Movimentacao> findByPeriodo(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

    @Query("SELECT m FROM Movimentacao m WHERE m.tipo = :tipo AND m.dataMovimentacao BETWEEN :inicio AND :fim")
    List<Movimentacao> findByTipoAndPeriodo(@Param("tipo") TipoMovimentacao tipo, @Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);
}
