package com.vivo.challenge.backend.last.dance.api.controller;

import com.vivo.challenge.backend.last.dance.api.domain.Tarefa;
import com.vivo.challenge.backend.last.dance.api.domain.Usuario;
import com.vivo.challenge.backend.last.dance.api.dto.TarefaDTO;
import com.vivo.challenge.backend.last.dance.api.dto.TarefaDTOAtualizacao;
import com.vivo.challenge.backend.last.dance.api.infra.service.TokenService;
import com.vivo.challenge.backend.last.dance.api.repository.TarefaRepository;
import com.vivo.challenge.backend.last.dance.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController()
@RequestMapping("/usuario")
public class TarefaController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping("/criar/tarefa")
    public ResponseEntity criarTarefa(@RequestHeader("Authorization") String bearerToken, @RequestBody TarefaDTO dto){
        String token = bearerToken.replace("Bearer ","");
        String email = tokenService.verifcarToken(token);
        if(email == null){
            return ResponseEntity.status(401).build();
        }
        Usuario usuario = usuarioRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado pelo email"));
        if(usuario == null){
            return ResponseEntity.status(401).build();
        }
        Optional<Usuario> colaborador = usuarioRepository.findByEmail(dto.emailColaborador());
        if (colaborador.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        Tarefa tarefa = new Tarefa(dto.titulo(),dto.descricao(),dto.data(), colaborador.get());
        tarefaRepository.save(tarefa);
        return ResponseEntity.ok(tarefa);
    }

    @GetMapping("/listar/tarefas")
    public ResponseEntity<List<Tarefa>> listarTarefas(@RequestHeader("Authorization") String bearerToken){
        String token = bearerToken.replace("Bearer ","");
        String email = tokenService.verifcarToken(token);
        Optional<Usuario> oUsuario = usuarioRepository.findByEmail(email);
        if (oUsuario.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        Usuario usuario = oUsuario.get();
        List<Tarefa> tarefas = tarefaRepository.findByUsuario(usuario);
        return ResponseEntity.ok(tarefas);
    }

    @PutMapping("/atualizar/finalizado")
    public ResponseEntity atualizarStatus(@RequestHeader("Authorization") String bearerToken, TarefaDTOAtualizacao dto){
        String token = bearerToken.replace("Bearer ", "");
        if(token.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        Optional<Tarefa> tarefa = tarefaRepository.findById(dto.id());
        if (tarefa.isEmpty()){
            return ResponseEntity.status(401).build();
        }
        tarefa.get().finalizar();
        return ResponseEntity.ok().build();
    }

}
