package com.acassio.tech.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "candidaturas", uniqueConstraints = @UniqueConstraint(columnNames = {"pessoa_id", "vaga_id"}))
public class Candidatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pessoa_id")
    private Pessoa pessoa;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vaga_id")
    private Vaga vaga;

    private Instant enviadaEm;

    protected Candidatura() {}

    public Candidatura(Pessoa pessoa, Vaga vaga) {
        this.pessoa = pessoa;
        this.vaga = vaga;
        this.enviadaEm = Instant.now();
    }

    public Long getId() { return id; }
    public Long getVagaId() { return vaga.getId(); }
    public Instant getEnviadaEm() { return enviadaEm; }
}
