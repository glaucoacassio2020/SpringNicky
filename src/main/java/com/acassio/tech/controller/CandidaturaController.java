package com.acassio.tech.controller;

import com.acassio.tech.dto.CandidaturaResposta;
import com.acassio.tech.service.CandidaturaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pessoas/{pessoaId}/candidaturas")
public class CandidaturaController {
    private final CandidaturaService service;

    public CandidaturaController(CandidaturaService service) {
        this.service = service;
    }

    @GetMapping
    public List<CandidaturaResposta> listar(@PathVariable Long pessoaId) {
        return service.listar(pessoaId);
    }

    @PostMapping
    public ResponseEntity<CandidaturaResposta> criar(@PathVariable Long pessoaId, @Valid @RequestBody Entrada entrada) {
        CandidaturaResposta resposta = service.criar(pessoaId, entrada.vagaId());
        return ResponseEntity.created(URI.create("/pessoas/" + pessoaId + "/candidaturas/" + resposta.id()))
                .body(resposta);
    }

    @PostMapping("/lote")
    @ResponseStatus(HttpStatus.CREATED)
    public List<CandidaturaResposta> lote(@PathVariable Long pessoaId, @Valid @RequestBody Lote entrada) {
        return service.criarLote(pessoaId, entrada.vagaIds());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long pessoaId, @PathVariable Long id) {
        service.apagar(pessoaId, id);
    }

    public record Entrada(@NotNull @Positive Long vagaId) {}
    public record Lote(@NotEmpty List<@NotNull @Positive Long> vagaIds) {}
}
