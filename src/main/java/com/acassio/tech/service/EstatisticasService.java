package com.acassio.tech.service;

import com.acassio.tech.model.Vaga;
import com.acassio.tech.repository.VagaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class EstatisticasService {

    // Recebe o REPOSITORY da parte 1, não o service dela.
    private final VagaRepository vagas;

    public EstatisticasService(VagaRepository vagas) {
        this.vagas = vagas;
    }

    public Map<String, Object> resumo() {
        return Map.of(
                "totalDeVagas", vagas.count(),
                "aceitamIniciante", vagas.countByAceitaInicianteTrue(),
                "porArea", agrupar(vagas.contarPorArea()),
                "porSenioridade", agrupar(vagas.contarPorSenioridade()));
    }

    private Map<String, Long> agrupar(List<Object[]> linhas) {
        Map<String, Long> contagens = new java.util.LinkedHashMap<>();
        for (Object[] linha : linhas) {
            contagens.put((String) linha[0], (Long) linha[1]);
        }
        return contagens;
    }
}
