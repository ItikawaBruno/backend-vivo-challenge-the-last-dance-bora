package com.vivo.challenge.backend.last.dance.api.repository;

import com.vivo.challenge.backend.last.dance.api.domain.Tarefa;
import com.vivo.challenge.backend.last.dance.api.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa,Long> {
    List<Tarefa> findByUsuario(Usuario usuario);
}
