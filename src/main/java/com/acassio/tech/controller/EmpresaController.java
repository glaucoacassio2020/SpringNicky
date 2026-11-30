package com.acassio.tech.controller;

import com.acassio.tech.dto.EmpresaEntrada;
import com.acassio.tech.dto.EmpresaResposta;
import com.acassio.tech.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    private final EmpresaService service;
    private final com.acassio.tech.service.VagaService vagas;

    public EmpresaController(EmpresaService service, com.acassio.tech.service.VagaService vagas) {
        this.service = service;
        this.vagas = vagas;
    }

    @GetMapping
    public List<EmpresaResposta> listar(@RequestParam(defaultValue = "") String nome) {
        return service.listar(nome.strip());
    }

    @GetMapping("/{slug}/vagas")
    public com.acassio.tech.dto.PaginaVagas vagas(@PathVariable String slug,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return vagas.porEmpresa(slug, page, size);
    }

    @GetMapping("/{slug}")
    public EmpresaResposta porSlug(@PathVariable String slug) {
        return service.buscarPorSlug(slug);
    }

    @PostMapping
    public ResponseEntity<EmpresaResposta> criar(@Valid @RequestBody EmpresaEntrada entrada) {
        EmpresaResposta salva = service.criar(entrada);
        return ResponseEntity.created(URI.create("/empresas/" + salva.slug())).body(salva);
    }

    @PutMapping("/{slug}")
    public EmpresaResposta trocar(@PathVariable String slug,
                                  @Valid @RequestBody EmpresaEntrada entrada) {
        return service.trocar(slug, entrada);
    }

    @DeleteMapping("/{slug}")
    public ResponseEntity<Void> apagar(@PathVariable String slug) {
        service.apagar(slug);
        return ResponseEntity.noContent().build();
    }
}
