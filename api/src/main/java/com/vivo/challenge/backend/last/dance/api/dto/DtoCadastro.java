package com.vivo.challenge.backend.last.dance.api.dto;

import com.vivo.challenge.backend.last.dance.api.domain.Role;

public record DtoCadastro(String nome, String email, String senha,Role role, String emailGestor) {
}
