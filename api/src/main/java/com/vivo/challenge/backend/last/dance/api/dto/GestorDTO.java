package com.vivo.challenge.backend.last.dance.api.dto;

import com.vivo.challenge.backend.last.dance.api.domain.Usuario;

import java.util.List;

public record GestorDTO(String nome, List<Usuario> colaboradores) {
}
