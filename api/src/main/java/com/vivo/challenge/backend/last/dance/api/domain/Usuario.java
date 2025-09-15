package com.vivo.challenge.backend.last.dance.api.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.vivo.challenge.backend.last.dance.api.dto.DtoCadastro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;
    private String senha;
    private String email;


    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "gestor_id")
    @JsonIgnore
    private Usuario gestor;

    @OneToMany(mappedBy = "gestor", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Usuario> usuarios = new ArrayList<>();
    @OneToMany(mappedBy = "usuario")
    private List<Tarefa> tarefas;

    @OneToMany(mappedBy = "usuario")
    private List<Anotacao> anotacoes;

    //Para Gestor
    public Usuario(DtoCadastro dto,String senha) {
        this.nome = dto.nome();
        this.email = dto.email();
        this.senha = senha;
        this.role = dto.role();
    }

    public Usuario(DtoCadastro dto, String senha, String s) {
    }

    //Para o colaborador
    public Usuario(DtoCadastro dto, String senha, Usuario gestor) {
        this.nome = dto.nome();
        this.email = dto.email();
        this.senha = senha;
        this.role = dto.role();
        this.gestor = gestor;
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role.name()));
    }

}
