package com.acassio.tech.dto;

import java.util.List;

public record PaginaVagas(List<VagaResposta> conteudo, int pagina, int tamanho,
                          long totalDeElementos, int totalDePaginas) {
    public PaginaVagas(List<VagaResposta> conteudo, int pagina, int tamanho, long total) {
        this(conteudo, pagina, tamanho, total, (int) Math.ceil((double) total / tamanho));
    }
}
