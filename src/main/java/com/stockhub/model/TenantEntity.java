package com.stockhub.model;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class TenantEntity {

    @Column(name = "empresa_id")
    private Long empresaId;

    public Long getEmpresaId() {
        return empresaId;
    }

    public void setEmpresaId(Long empresaId) {
        this.empresaId = empresaId;
    }
}
