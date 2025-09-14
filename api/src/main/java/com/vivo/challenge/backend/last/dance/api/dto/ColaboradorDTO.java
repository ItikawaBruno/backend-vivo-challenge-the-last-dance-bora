package com.vivo.challenge.backend.last.dance.api.dto;

import com.vivo.challenge.backend.last.dance.api.domain.Tarefa;

import java.util.List;

public record ColaboradorDTO(String nome, Double porcentagem, List<Tarefa> tarefasPendentes) {
}
