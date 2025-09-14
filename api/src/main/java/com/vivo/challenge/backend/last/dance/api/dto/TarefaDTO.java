package com.vivo.challenge.backend.last.dance.api.dto;

import java.time.LocalDate;

public record TarefaDTO(String titulo, String descricao, LocalDate data, String emailColaborador) {
}
