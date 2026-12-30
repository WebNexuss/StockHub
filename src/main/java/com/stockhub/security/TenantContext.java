package com.stockhub.security;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class TenantContext {

    private static final String TENANT_HEADER = "X-Empresa-ID";

    public Long getCurrentEmpresaId() {
        ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attr != null) {
            String headerVal = attr.getRequest().getHeader(TENANT_HEADER);
            if (headerVal != null && !headerVal.isEmpty()) {
                try {
                    return Long.valueOf(headerVal);
                } catch (NumberFormatException e) {
                    // Ignora e retorna default
                }
            }
        }
        // Retorna empresa padrão se não fornecido
        return 1L;
    }
}
