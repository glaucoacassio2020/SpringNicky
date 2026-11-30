package com.acassio.tech.service;

import com.acassio.tech.dto.CandidaturaResposta;
import com.acassio.tech.exception.*;
import com.acassio.tech.model.*;
import com.acassio.tech.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CandidaturaService {
    private final CandidaturaRepository candidaturas;
    private final PessoaRepository pessoas;
    private final VagaRepository vagas;

    public CandidaturaService(CandidaturaRepository candidaturas, PessoaRepository pessoas, VagaRepository vagas) {
        this.candidaturas = candidaturas;
        this.pessoas = pessoas;
        this.vagas = vagas;
    }

    public List<CandidaturaResposta> listar(Long pessoaId) {
        pessoa(pessoaId);
        return candidaturas.findByPessoa_IdOrderById(pessoaId).stream()
                .map(c -> resposta(pessoaId, c)).toList();
    }

    @Transactional
    public CandidaturaResposta criar(Long pessoaId, Long vagaId) {
        return cadastrar(pessoa(pessoaId), vagaId);
    }

    @Transactional
    public List<CandidaturaResposta> criarLote(Long pessoaId, List<Long> vagaIds) {
        Pessoa pessoa = pessoa(pessoaId);
        List<CandidaturaResposta> respostas = new ArrayList<>();
        for (Long vagaId : vagaIds) {
            respostas.add(cadastrar(pessoa, vagaId));
        }
        return respostas;
    }

    @Transactional
    public void apagar(Long pessoaId, Long id) {
        Candidatura candidatura = candidaturas.findByIdAndPessoa_Id(id, pessoaId)
                .orElseThrow(() -> new RecursoNaoEncontrado("Candidatura não encontrada: " + id));
        candidaturas.delete(candidatura);
    }

    private Pessoa pessoa(Long id) {
        return pessoas.findById(id).orElseThrow(() -> new RecursoNaoEncontrado("Pessoa não encontrada: " + id));
    }

    private CandidaturaResposta cadastrar(Pessoa pessoa, Long vagaId) {
        Vaga vaga = vagas.findById(vagaId).orElseThrow(
                () -> new IllegalArgumentException("Vaga não encontrada: " + vagaId));
        if (candidaturas.existsByPessoa_IdAndVaga_Id(pessoa.getId(), vagaId)) {
            throw new Conflito("Esta pessoa já se candidatou a esta vaga.");
        }
        Candidatura candidatura = candidaturas.save(new Candidatura(pessoa, vaga));
        return resposta(pessoa.getId(), candidatura);
    }

    private CandidaturaResposta resposta(Long pessoaId, Candidatura candidatura) {
        return new CandidaturaResposta(candidatura.getId(), pessoaId,
                candidatura.getVagaId(), candidatura.getEnviadaEm());
    }
}
