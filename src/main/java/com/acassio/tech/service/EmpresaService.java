package com.acassio.tech.service;

import com.acassio.tech.model.Empresa;
import com.acassio.tech.dto.EmpresaEntrada;
import com.acassio.tech.repository.EmpresaRepository;
import com.acassio.tech.dto.EmpresaResposta;
import com.acassio.tech.exception.RecursoNaoEncontrado;
import com.acassio.tech.exception.SlugDuplicado;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@org.springframework.transaction.annotation.Transactional(readOnly = true)
public class EmpresaService {

    private final EmpresaRepository repository;

    private final com.acassio.tech.repository.VagaRepository vagas;

    public EmpresaService(EmpresaRepository repository, com.acassio.tech.repository.VagaRepository vagas) {
        this.repository = repository;
        this.vagas = vagas;
    }

    public List<EmpresaResposta> listar(String nome) {
        return repository.findByNomeContainingIgnoreCaseOrderById(nome).stream().map(EmpresaService::paraResposta).toList();
    }

    public EmpresaResposta buscarPorSlug(String slug) {
        return paraResposta(encontrar(slug));
    }

    @org.springframework.transaction.annotation.Transactional
    public EmpresaResposta criar(EmpresaEntrada entrada) {
        if (repository.findBySlug(entrada.slug()).isPresent()) {
            throw new SlugDuplicado(entrada.slug());
        }
        Empresa registro = new Empresa(entrada.nome(), entrada.slug(), entrada.site(), entrada.descricao());
        return paraResposta(repository.save(registro));
    }

    @org.springframework.transaction.annotation.Transactional
    public EmpresaResposta trocar(String slug, EmpresaEntrada entrada) {
        Empresa registro = encontrar(slug);
        if (!slug.equals(entrada.slug())) {
            throw new IllegalArgumentException("o slug do corpo deve ser igual ao da URL");
        }
        registro.setNome(entrada.nome());
        registro.setSlug(entrada.slug());
        registro.setSite(entrada.site());
        registro.setDescricao(entrada.descricao());
        return paraResposta(registro);
    }

    @org.springframework.transaction.annotation.Transactional
    public void apagar(String slug) {
        Empresa empresa = encontrar(slug);
        if (vagas.existsByEmpresa_Slug(slug)) {
            throw new com.acassio.tech.exception.Conflito("Exclua as vagas da empresa primeiro.");
        }
        repository.delete(empresa);
    }

    private Empresa encontrar(String slug) {
        return repository.findBySlug(slug)
                .orElseThrow(() -> new RecursoNaoEncontrado("Empresa não encontrada: " + slug));
    }

    public static EmpresaResposta paraResposta(Empresa registro) {
        return new EmpresaResposta(registro.getId(), registro.getNome(), registro.getSlug(), registro.getSite(), registro.getDescricao());
    }
}
