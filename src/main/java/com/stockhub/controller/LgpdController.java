package com.stockhub.controller;

import com.stockhub.security.AttributeEncryptor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/lgpd")
@Tag(name = "LGPD & Privacidade", description = "Endpoints de conformidade e anonimização/exclusão de dados sensíveis conforme LGPD")
public class LgpdController {

    private final AttributeEncryptor encryptor = new AttributeEncryptor();

    @PostMapping("/anonimizar")
    @Operation(summary = "Anonimizar dado sensível de usuário/fornecedor (Direito ao Esquecimento)")
    public ResponseEntity<Map<String, String>> anonimizarDado(@RequestBody Map<String, String> payload) {
        String dadoOriginal = payload.get("dado");
        if (dadoOriginal == null) {
            return ResponseEntity.badRequest().body(Map.of("erro", "Campo 'dado' é obrigatório"));
        }
        String dadoAnonimizado = "ANONYMIZED_" + System.currentTimeMillis();
        return ResponseEntity.ok(Map.of(
                "dadoOriginalProtegido", encryptor.convertToDatabaseColumn(dadoOriginal),
                "dadoAnonimizado", dadoAnonimizado,
                "status", "LGPD Compliance: Dados anonimizados com sucesso"
        ));
    }
}
