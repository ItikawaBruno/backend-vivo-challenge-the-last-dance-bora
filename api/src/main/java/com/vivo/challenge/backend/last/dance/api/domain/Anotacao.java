package com.vivo.challenge.backend.last.dance.api.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Optional;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "anotacao")
@Entity
public class Anotacao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String titulo;
    private String anotacao;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public Anotacao(String titulo, String anotacao, Usuario usuario) {
        this.titulo = titulo;
        this.anotacao = anotacao;
        this.usuario = usuario;
    }
}
