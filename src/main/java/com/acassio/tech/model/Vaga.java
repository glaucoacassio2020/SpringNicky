package com.acassio.tech.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vagas")
public class Vaga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(length = 2000)
    private String descricao;

    private String area;

    private String senioridade;

    private String local;

    private boolean aceitaIniciante;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    @ManyToMany
    @JoinTable(name = "vaga_tecnologias", joinColumns = @JoinColumn(name = "vaga_id"),
            inverseJoinColumns = @JoinColumn(name = "tecnologia_id"))
    private java.util.Set<Tecnologia> tecnologias = new java.util.LinkedHashSet<>();

    public Vaga() {
    }

    public Vaga(Long id, String titulo, String descricao, String area, String senioridade, String local, boolean aceitaIniciante, Empresa empresa) {
        this(titulo, descricao, area, senioridade, local, aceitaIniciante, empresa);
        this.id = id;
    }

    public Vaga(String titulo, String descricao, String area, String senioridade, String local, boolean aceitaIniciante, Empresa empresa) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.area = area;
        this.senioridade = senioridade;
        this.local = local;
        this.aceitaIniciante = aceitaIniciante;
        this.empresa = empresa;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getSenioridade() {
        return senioridade;
    }

    public void setSenioridade(String senioridade) {
        this.senioridade = senioridade;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public boolean isAceitaIniciante() {
        return aceitaIniciante;
    }

    public void setAceitaIniciante(boolean aceitaIniciante) {
        this.aceitaIniciante = aceitaIniciante;
    }

    public java.util.Set<Tecnologia> getTecnologias() {
        return tecnologias;
    }

    public String getEmpresaSlug() {
        return empresa.getSlug();
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }
}
