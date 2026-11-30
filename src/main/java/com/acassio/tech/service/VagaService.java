package com.acassio.tech.service;

import com.acassio.tech.dto.*;
import com.acassio.tech.exception.RecursoNaoEncontrado;
import com.acassio.tech.model.*;
import com.acassio.tech.repository.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class VagaService {
    private final VagaRepository vagas;
    private final EmpresaRepository empresas;
    private final TecnologiaRepository tecnologias;

    public VagaService(VagaRepository vagas, EmpresaRepository empresas, TecnologiaRepository tecnologias) {
        this.vagas = vagas;
        this.empresas = empresas;
        this.tecnologias = tecnologias;
    }

    public PaginaVagas listar(int pagina, int tamanho, String sort) {
        String[] partes = sort.split(",", -1);
        if (!java.util.Set.of("id", "titulo", "area", "senioridade", "local", "aceitaIniciante").contains(partes[0])
                || partes.length > 2) {
            throw new IllegalArgumentException("Ordenação inválida.");
        }
        Sort.Direction direcao = partes.length == 2 ? Sort.Direction.fromString(partes[1]) : Sort.Direction.ASC;
        Sort ordem = Sort.by(direcao, partes[0]).and(Sort.by("id"));
        var resultado = vagas.findAll(PageRequest.of(Math.max(0, pagina), limitar(tamanho), ordem));
        return new PaginaVagas(resultado.getContent().stream().map(VagaService::paraResposta).toList(),
                resultado.getNumber(), resultado.getSize(), resultado.getTotalElements());
    }

    public PaginaVagas porEmpresa(String slug, int pagina, int tamanho) {
        long total = vagas.contarDaEmpresa(slug).orElseThrow(
                () -> new RecursoNaoEncontrado("Empresa não encontrada: " + slug));
        int numero = Math.max(0, pagina);
        int limite = limitar(tamanho);
        var conteudo = vagas.paginaDaEmpresa(slug, (long) numero * limite, limite);
        return new PaginaVagas(conteudo.stream().map(VagaService::paraResposta).toList(), numero, limite, total);
    }

    private int limitar(int tamanho) {
        return Math.max(1, Math.min(20, tamanho));
    }

    public VagaResposta buscarPorId(Long id) {
        return paraResposta(encontrar(id));
    }

    @Transactional
    public VagaResposta criar(VagaEntrada entrada) {
        Vaga vaga = new Vaga();
        preencher(vaga, entrada);
        return paraResposta(vagas.save(vaga));
    }

    @Transactional
    public VagaResposta trocar(Long id, VagaEntrada entrada) {
        Vaga vaga = encontrar(id);
        preencher(vaga, entrada);
        return paraResposta(vaga);
    }

    @Transactional
    public void apagar(Long id) {
        vagas.delete(encontrar(id));
    }

    private Vaga encontrar(Long id) {
        return vagas.findById(id).orElseThrow(() -> new RecursoNaoEncontrado("Vaga não encontrada: " + id));
    }

    private void preencher(Vaga vaga, VagaEntrada entrada) {
        Empresa empresa = empresas.findBySlug(entrada.empresaSlug()).orElseThrow(
                () -> new IllegalArgumentException("Empresa inexistente: " + entrada.empresaSlug()));
        vaga.setTitulo(entrada.titulo());
        vaga.setDescricao(entrada.descricao());
        vaga.setArea(entrada.area());
        vaga.setSenioridade(entrada.senioridade());
        vaga.setLocal(entrada.local());
        vaga.setAceitaIniciante(entrada.aceitaIniciante());
        vaga.setEmpresa(empresa);
        if (entrada.tecnologias() != null) {
            vaga.getTecnologias().clear();
            for (String nome : entrada.tecnologias()) {
                String chave = nome.strip().toLowerCase(java.util.Locale.ROOT);
                Tecnologia tecnologia = tecnologias.findByNome(chave)
                        .orElseGet(() -> tecnologias.save(new Tecnologia(chave)));
                vaga.getTecnologias().add(tecnologia);
            }
        }
    }

    public static VagaResposta paraResposta(Vaga vaga) {
        return new VagaResposta(vaga.getId(), vaga.getTitulo(), vaga.getArea(), vaga.getSenioridade(),
                vaga.getLocal(), vaga.isAceitaIniciante(), vaga.getEmpresaSlug(),
                vaga.getTecnologias().stream().map(Tecnologia::getNome).sorted().toList());
    }
}
