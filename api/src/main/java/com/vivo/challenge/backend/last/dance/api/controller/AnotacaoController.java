package com.vivo.challenge.backend.last.dance.api.controller;

import com.vivo.challenge.backend.last.dance.api.domain.Anotacao;
import com.vivo.challenge.backend.last.dance.api.domain.Tarefa;
import com.vivo.challenge.backend.last.dance.api.domain.Usuario;
import com.vivo.challenge.backend.last.dance.api.dto.ANotacaoDTO;
import com.vivo.challenge.backend.last.dance.api.dto.AnotacaoDTOAtualiza;
import com.vivo.challenge.backend.last.dance.api.infra.service.TokenService;
import com.vivo.challenge.backend.last.dance.api.repository.AnotacaoRepository;
import com.vivo.challenge.backend.last.dance.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController("/anotacao")
public class AnotacaoController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AnotacaoRepository anotacaoRepository;

    @PostMapping
    public ResponseEntity<Anotacao> criarAnotacao(@RequestHeader("Authorization") String bearerToken, ANotacaoDTO dto){
        String token = bearerToken.replace("Bearer ","");
        String email = tokenService.verifcarToken(token);
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if (usuario.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        Anotacao anotacao = new Anotacao(dto.titulo(), dto.anotacao(),usuario.get());
        anotacaoRepository.save(anotacao);
        return ResponseEntity.ok(anotacao);
    }

    @GetMapping
    public ResponseEntity<List<Anotacao>> listarAnotacoes(@RequestHeader("Authorization") String bearerToken){
        String token = bearerToken.replace("Bearer ","");
        String email = tokenService.verifcarToken(token);
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if(usuario.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        List<Anotacao> anotacoes = anotacaoRepository.findByUsuario(usuario);
        return ResponseEntity.ok(anotacoes);
    }

    @PutMapping
    public ResponseEntity removerAnotacao(@RequestHeader("Authorization") String bearerToken, AnotacaoDTOAtualiza dto){
        String token = bearerToken.replace("Bearer ","");
        String email = tokenService.verifcarToken(token);
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if (usuario.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        anotacaoRepository.deleteById(dto.id());

        return ResponseEntity.ok().build();
    }

}
