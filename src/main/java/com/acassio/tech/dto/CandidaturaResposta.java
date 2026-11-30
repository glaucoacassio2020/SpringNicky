package com.acassio.tech.dto;

import java.time.Instant;

public record CandidaturaResposta(Long id, Long pessoaId, Long vagaId, Instant enviadaEm) {}
