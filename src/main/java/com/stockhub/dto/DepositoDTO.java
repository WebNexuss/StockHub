package com.stockhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DepositoDTO {
    private Long id;
    
    @NotBlank(message = "O nome do depósito é obrigatório")
    private String nome;
    
    private String localizacao;
    
    @NotNull(message = "O ID da obra é obrigatório")
    private Long obraId;
    
    private String obraNome;

    public DepositoDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public Long getObraId() { return obraId; }
    public void setObraId(Long obraId) { this.obraId = obraId; }
    public String getObraNome() { return obraNome; }
    public void setObraNome(String obraNome) { this.obraNome = obraNome; }
}
