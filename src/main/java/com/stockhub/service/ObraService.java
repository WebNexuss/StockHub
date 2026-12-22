package com.stockhub.service;

import com.stockhub.dto.ObraDTO;
import com.stockhub.model.Obra;
import com.stockhub.repository.ObraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ObraService {

    private final ObraRepository obraRepository;

    public ObraService(ObraRepository obraRepository) {
        this.obraRepository = obraRepository;
    }

    @Transactional
    public ObraDTO criar(ObraDTO dto) {
        Obra obra = new Obra();
        obra.setNome(dto.getNome());
        obra.setEndereco(dto.getEndereco());
        obra.setResponsavel(dto.getResponsavel());
        if (dto.getAtiva() != null) {
            obra.setAtiva(dto.getAtiva());
        }
        
        Obra salva = obraRepository.save(obra);
        return toDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<ObraDTO> listarTodas() {
        return obraRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ObraDTO buscarPorId(Long id) {
        Obra obra = obraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Obra não encontrada com ID: " + id));
        return toDTO(obra);
    }

    @Transactional
    public ObraDTO atualizar(Long id, ObraDTO dto) {
        Obra obra = obraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Obra não encontrada com ID: " + id));
        
        obra.setNome(dto.getNome());
        obra.setEndereco(dto.getEndereco());
        obra.setResponsavel(dto.getResponsavel());
        if (dto.getAtiva() != null) {
            obra.setAtiva(dto.getAtiva());
        }
        
        Obra atualizada = obraRepository.save(obra);
        return toDTO(atualizada);
    }

    @Transactional
    public void deletar(Long id) {
        if (!obraRepository.existsById(id)) {
            throw new RuntimeException("Obra não encontrada com ID: " + id);
        }
        obraRepository.deleteById(id);
    }

    private ObraDTO toDTO(Obra o) {
        ObraDTO dto = new ObraDTO();
        dto.setId(o.getId());
        dto.setNome(o.getNome());
        dto.setEndereco(o.getEndereco());
        dto.setResponsavel(o.getResponsavel());
        dto.setAtiva(o.getAtiva());
        return dto;
    }
}
