package com.acassio.tech.service;

import com.acassio.tech.repository.VagaRepository;
import com.acassio.tech.dto.VagaResposta;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class BuscaService {

    // O repository da parte 1, não o service dela — igual à aula 02.
    private final VagaRepository repository;

    public BuscaService(VagaRepository repository) {
        this.repository = repository;
    }

    public List<VagaResposta> buscar(String area, String senioridade, Boolean iniciante,
                                     String empresa, String tecnologia) {
        String nome = tecnologia == null ? null : tecnologia.strip().toLowerCase(java.util.Locale.ROOT);
        return repository.buscar(area, senioridade, iniciante, empresa, nome)
                .stream().map(VagaService::paraResposta).toList();
    }
}
