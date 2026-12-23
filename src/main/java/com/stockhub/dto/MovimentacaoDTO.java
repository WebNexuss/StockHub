package com.stockhub.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MovimentacaoDTO {
    private Long id;
    private String tipo; // ENTRADA ou SAIDA
    
    @NotNull(message = "O ID do material é obrigatório")
    private Long materialId;
    private String materialNome;
    
    @NotNull(message = "O ID do depósito é obrigatório")
    private Long depositoId;
    private String depositoNome;
    
    @NotNull(message = "A quantidade é obrigatória")
    @Positive(message = "A quantidade deve ser positiva")
    private BigDecimal quantidade;
    
    private BigDecimal precoUnitario; // Opcional, fallback para o preço cadastrado do material
    
    private String notaFiscal;
    private String fornecedorOuDestino;
    private String observacoes;
    private LocalDateTime dataMovimentacao;
    private String responsavel;

    public MovimentacaoDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Long getMaterialId() { return materialId; }
    public void setMaterialId(Long materialId) { this.materialId = materialId; }
    public String getMaterialNome() { return materialNome; }
    public void setMaterialNome(String materialNome) { this.materialNome = materialNome; }
    public Long getDepositoId() { return depositoId; }
    public void setDepositoId(Long depositoId) { this.depositoId = depositoId; }
    public String getDepositoNome() { return depositoNome; }
    public void setDepositoNome(String depositoNome) { this.depositoNome = depositoNome; }
    public BigDecimal getQuantidade() { return quantidade; }
    public void setQuantidade(BigDecimal quantidade) { this.quantidade = quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
    public String getNotaFiscal() { return notaFiscal; }
    public void setNotaFiscal(String notaFiscal) { this.notaFiscal = notaFiscal; }
    public String getFornecedorOuDestino() { return fornecedorOuDestino; }
    public void setFornecedorOuDestino(String fornecedorOuDestino) { this.fornecedorOuDestino = fornecedorOuDestino; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public LocalDateTime getDataMovimentacao() { return dataMovimentacao; }
    public void setDataMovimentacao(LocalDateTime dataMovimentacao) { this.dataMovimentacao = dataMovimentacao; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}
