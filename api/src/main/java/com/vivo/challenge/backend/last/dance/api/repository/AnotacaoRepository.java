package com.vivo.challenge.backend.last.dance.api.repository;

import com.vivo.challenge.backend.last.dance.api.domain.Anotacao;
import com.vivo.challenge.backend.last.dance.api.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnotacaoRepository extends JpaRepository<Anotacao,Long> {

    List<Anotacao> findByUsuario(Optional<Usuario> usuario);
}
