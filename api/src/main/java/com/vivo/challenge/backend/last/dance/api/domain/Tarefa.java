package com.vivo.challenge.backend.last.dance.api.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tarefa")
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String titulo;
    private String descricao;
    private Status status;
    private Double nota;
    private LocalDate prazo;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public Tarefa(String titulo, String descricao, LocalDate data,Usuario usuario) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = data;
        this.usuario = usuario;
        this.status = Status.PENDENTE;
    }

    public void finalizar() {
        this.status = Status.FINALIZADO;
    }
}
