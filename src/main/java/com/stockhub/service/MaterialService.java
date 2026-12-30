package com.stockhub.service;

import com.stockhub.dto.MaterialDTO;
import com.stockhub.model.Material;
import com.stockhub.repository.MaterialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Transactional
    public MaterialDTO criar(MaterialDTO dto) {
        Material material = new Material();
        material.setNome(dto.getNome());
        material.setDescricao(dto.getDescricao());
        material.setUnidadeMedida(dto.getUnidadeMedida());
        material.setPrecoUnitario(dto.getPrecoUnitario());
        material.setEstoqueMinimo(dto.getEstoqueMinimo() != null ? dto.getEstoqueMinimo() : java.math.BigDecimal.ZERO);
        
        Material salvo = materialRepository.save(material);
        return toDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<MaterialDTO> listarTodos() {
        return materialRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MaterialDTO buscarPorId(Long id) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado com ID: " + id));
        return toDTO(material);
    }

    @Transactional
    public MaterialDTO atualizar(Long id, MaterialDTO dto) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado com ID: " + id));
        
        material.setNome(dto.getNome());
        material.setDescricao(dto.getDescricao());
        material.setUnidadeMedida(dto.getUnidadeMedida());
        material.setPrecoUnitario(dto.getPrecoUnitario());
        if (dto.getEstoqueMinimo() != null) {
            material.setEstoqueMinimo(dto.getEstoqueMinimo());
        }
        
        Material atualizado = materialRepository.save(material);
        return toDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        if (!materialRepository.existsById(id)) {
            throw new RuntimeException("Material não encontrado com ID: " + id);
        }
        materialRepository.deleteById(id);
    }

    private MaterialDTO toDTO(Material m) {
        MaterialDTO dto = new MaterialDTO();
        dto.setId(m.getId());
        dto.setNome(m.getNome());
        dto.setDescricao(m.getDescricao());
        dto.setUnidadeMedida(m.getUnidadeMedida());
        dto.setPrecoUnitario(m.getPrecoUnitario());
        dto.setEstoqueMinimo(m.getEstoqueMinimo());
        return dto;
    }
}
