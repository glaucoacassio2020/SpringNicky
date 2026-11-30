package com.acassio.tech;

import com.acassio.tech.model.*;
import com.acassio.tech.repository.*;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Component
public class DadosIniciais implements CommandLineRunner {
    private final EmpresaRepository empresas;
    private final PessoaRepository pessoas;
    private final VagaRepository vagas;

    public DadosIniciais(EmpresaRepository empresas, PessoaRepository pessoas, VagaRepository vagas) {
        this.empresas = empresas;
        this.pessoas = pessoas;
        this.vagas = vagas;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (empresas.count() != 0) return;
        empresas.saveAll(List.of(
                new Empresa("Aurora Tech", "aurora-tech", "https://aurora.tech", "Produto de gestão para clínicas. Time pequeno, remoto desde 2020."),
                new Empresa("Nuvem Rosa", "nuvem-rosa", "https://nuvemrosa.com.br", "Consultoria de dados para o varejo do Nordeste."),
                new Empresa("Mareh Digital", "mareh-digital", "https://mareh.digital", "Agência de produtos digitais em Olinda."),
                new Empresa("Coral Labs", "coral-labs", "https://corallabs.io", "Plataforma de educação corporativa."),
                new Empresa("Tucano Systems", "tucano-systems", "https://tucano.sys.br", "Integrações e APIs para logística.")
        ));
        pessoas.saveAll(List.of(
                new Pessoa("Ana Nogueira", "ana@exemplo.com", "Front-end", "Júnior"),
                new Pessoa("Bruno Sales", "bruno@exemplo.com", "Back-end", "Júnior"),
                new Pessoa("Carla Menezes", "carla@exemplo.com", "Dados", "Estágio"),
                new Pessoa("Diego Tavares", "diego@exemplo.com", "Front-end", "Pleno"),
                new Pessoa("Elisa Prado", "elisa@exemplo.com", "Mobile", "Júnior"),
                new Pessoa("Fábio Vasconcelos", "fabio@exemplo.com", "Back-end", "Pleno")
        ));
        vagas.saveAll(List.of(
                new Vaga("Pessoa Desenvolvedora Front-end Júnior", "Telas do produto em React e Next.js, pareando com gente mais experiente.", "Front-end", "Júnior", "Remoto", true, empresa("aurora-tech")),
                new Vaga("Estágio em Front-end", "Primeiro contato com HTML, CSS e JavaScript num time de agência.", "Front-end", "Estágio", "Presencial · Olinda", true, empresa("mareh-digital")),
                new Vaga("Pessoa Desenvolvedora Front-end Pleno", "Dono de features inteiras, do desenho à publicação.", "Front-end", "Pleno", "Remoto", false, empresa("nuvem-rosa")),
                new Vaga("Pessoa Desenvolvedora React Júnior", "Interface da plataforma de cursos, com foco em acessibilidade.", "Front-end", "Júnior", "Híbrido · Recife", true, empresa("coral-labs")),
                new Vaga("Pessoa Desenvolvedora Java Júnior", "APIs REST com Spring Boot, integrando transportadoras.", "Back-end", "Júnior", "Remoto", true, empresa("tucano-systems")),
                new Vaga("Pessoa Desenvolvedora Back-end Pleno", "Serviços de agendamento e faturamento, com fila e cache.", "Back-end", "Pleno", "Remoto", false, empresa("aurora-tech")),
                new Vaga("Pessoa Desenvolvedora Node Pleno", "Serviço de trilhas e progresso, em TypeScript.", "Back-end", "Pleno", "Híbrido · Recife", false, empresa("coral-labs")),
                new Vaga("Analista de Dados Júnior", "SQL, planilhas e construção de painéis para clientes do varejo.", "Dados", "Júnior", "Híbrido · Recife", true, empresa("nuvem-rosa")),
                new Vaga("Estágio em Dados", "Limpeza de base e primeiros painéis, com acompanhamento semanal.", "Dados", "Estágio", "Remoto", true, empresa("nuvem-rosa")),
                new Vaga("Pessoa Engenheira de Dados Pleno", "Pipelines de rastreamento de carga, em Python e SQL.", "Dados", "Pleno", "Remoto", false, empresa("tucano-systems")),
                new Vaga("Pessoa Desenvolvedora Mobile Júnior", "Aplicativos em React Native para clientes da agência.", "Mobile", "Júnior", "Remoto", true, empresa("mareh-digital")),
                new Vaga("Pessoa Desenvolvedora Android Júnior", "Aplicativo de agenda para as clínicas parceiras.", "Mobile", "Júnior", "Presencial · Recife", false, empresa("aurora-tech"))
        ));
    }

    private Empresa empresa(String slug) {
        return empresas.findBySlug(slug).orElseThrow();
    }
}
