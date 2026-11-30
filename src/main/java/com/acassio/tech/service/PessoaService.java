package com.acassio.tech.service;

import com.acassio.tech.model.Pessoa;
import com.acassio.tech.dto.PessoaEntrada;
import com.acassio.tech.repository.PessoaRepository;
import com.acassio.tech.dto.PessoaResposta;
import com.acassio.tech.exception.RecursoNaoEncontrado;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class PessoaService {

    private final PessoaRepository repository;

    private final com.acassio.tech.repository.CandidaturaRepository candidaturas;

    public PessoaService(PessoaRepository repository, com.acassio.tech.repository.CandidaturaRepository candidaturas) {
        this.repository = repository;
        this.candidaturas = candidaturas;
    }

    public List<PessoaResposta> listar() {
        return repository.findAll(org.springframework.data.domain.Sort.by("id")).stream().map(PessoaService::paraResposta).toList();
    }

    public PessoaResposta buscarPorId(Long id) {
        return paraResposta(encontrar(id));
    }

    @org.springframework.transaction.annotation.Transactional
    public PessoaResposta criar(PessoaEntrada entrada) {
        String email = normalizarEmail(entrada.email());
        if (repository.existsByEmailIgnoreCase(email)) {
            throw new com.acassio.tech.exception.Conflito("E-mail já cadastrado.");
        }
        Pessoa registro = new Pessoa(entrada.nome(), email, entrada.area(), entrada.senioridade());
        return paraResposta(repository.save(registro));
    }

    @org.springframework.transaction.annotation.Transactional
    public PessoaResposta trocar(Long id, PessoaEntrada entrada) {
        Pessoa registro = encontrar(id);
        registro.setNome(entrada.nome());
        String email = normalizarEmail(entrada.email());
        if (repository.existsByEmailIgnoreCaseAndIdNot(email, id)) {
            throw new com.acassio.tech.exception.Conflito("E-mail já cadastrado.");
        }
        registro.setEmail(email);
        registro.setArea(entrada.area());
        registro.setSenioridade(entrada.senioridade());
        return paraResposta(registro);
    }

    @org.springframework.transaction.annotation.Transactional
    public void apagar(Long id) {
        Pessoa pessoa = encontrar(id);
        candidaturas.deleteDaPessoa(id);
        repository.delete(pessoa);
    }

    private String normalizarEmail(String email) {
        return email.strip().toLowerCase(java.util.Locale.ROOT);
    }

    private Pessoa encontrar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Pessoa não encontrada: " + id));
    }

    public static PessoaResposta paraResposta(Pessoa registro) {
        return new PessoaResposta(registro.getId(), registro.getNome(), registro.getEmail(), registro.getArea(), registro.getSenioridade());
    }
}
