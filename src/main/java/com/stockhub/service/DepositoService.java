package com.stockhub.service;

import com.stockhub.dto.DepositoDTO;
import com.stockhub.model.Deposito;
import com.stockhub.model.Obra;
import com.stockhub.repository.DepositoRepository;
import com.stockhub.repository.ObraRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepositoService {

    private final DepositoRepository depositoRepository;
    private final ObraRepository obraRepository;

    public DepositoService(DepositoRepository depositoRepository, ObraRepository obraRepository) {
        this.depositoRepository = depositoRepository;
        this.obraRepository = obraRepository;
    }

    @Transactional
    public DepositoDTO criar(DepositoDTO dto) {
        Obra obra = obraRepository.findById(dto.getObraId())
                .orElseThrow(() -> new RuntimeException("Obra não encontrada com ID: " + dto.getObraId()));

        Deposito deposito = new Deposito();
        deposito.setNome(dto.getNome());
        deposito.setLocalizacao(dto.getLocalizacao());
        deposito.setObra(obra);
        
        Deposito salvo = depositoRepository.save(deposito);
        return toDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<DepositoDTO> listarTodos() {
        return depositoRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DepositoDTO buscarPorId(Long id) {
        Deposito deposito = depositoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depósito não encontrado com ID: " + id));
        return toDTO(deposito);
    }

    @Transactional
    public DepositoDTO atualizar(Long id, DepositoDTO dto) {
        Deposito deposito = depositoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Depósito não encontrado com ID: " + id));

        Obra obra = obraRepository.findById(dto.getObraId())
                .orElseThrow(() -> new RuntimeException("Obra não encontrada com ID: " + dto.getObraId()));

        deposito.setNome(dto.getNome());
        deposito.setLocalizacao(dto.getLocalizacao());
        deposito.setObra(obra);
        
        Deposito atualizado = depositoRepository.save(deposito);
        return toDTO(atualizado);
    }

    @Transactional
    public void deletar(Long id) {
        if (!depositoRepository.existsById(id)) {
            throw new RuntimeException("Depósito não encontrado com ID: " + id);
        }
        depositoRepository.deleteById(id);
    }

    private DepositoDTO toDTO(Deposito d) {
        DepositoDTO dto = new DepositoDTO();
        dto.setId(d.getId());
        dto.setNome(d.getNome());
        dto.setLocalizacao(d.getLocalizacao());
        if (d.getObra() != null) {
            dto.setObraId(d.getObra().getId());
            dto.setObraNome(d.getObra().getNome());
        }
        return dto;
    }
}
