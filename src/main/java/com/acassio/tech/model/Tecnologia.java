package com.acassio.tech.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tecnologias")
public class Tecnologia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    protected Tecnologia() {}

    public Tecnologia(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
