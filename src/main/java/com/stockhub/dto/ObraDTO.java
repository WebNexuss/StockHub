package com.stockhub.dto;

import jakarta.validation.constraints.NotBlank;

public class ObraDTO {
    private Long id;
    
    @NotBlank(message = "O nome da obra é obrigatório")
    private String nome;
    
    @NotBlank(message = "O endereço é obrigatório")
    private String endereco;
    
    private String responsavel;
    private Boolean ativa;

    public ObraDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    public Boolean getAtiva() { return ativa; }
    public void setAtiva(Boolean ativa) { this.ativa = ativa; }
}
