package com.vivo.challenge.backend.last.dance.api.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Login {

    private String senha;
    private String email;

}
