package com.vivo.challenge.backend.last.dance.api.controller;

import com.vivo.challenge.backend.last.dance.api.domain.Role;
import com.vivo.challenge.backend.last.dance.api.domain.Status;
import com.vivo.challenge.backend.last.dance.api.domain.Tarefa;
import com.vivo.challenge.backend.last.dance.api.domain.Usuario;
import com.vivo.challenge.backend.last.dance.api.dto.DtoCadastro;
import com.vivo.challenge.backend.last.dance.api.dto.GestorDTO;
import com.vivo.challenge.backend.last.dance.api.dto.ColaboradorDTO;
import com.vivo.challenge.backend.last.dance.api.infra.service.TokenService;
import com.vivo.challenge.backend.last.dance.api.repository.TarefaRepository;
import com.vivo.challenge.backend.last.dance.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class UsuarioController {

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping("/cadastro")
    public ResponseEntity<Usuario> cadastrar(@RequestBody DtoCadastro dto){
        Usuario usuario = new Usuario();
        if (dto.role() == Role.GESTOR) {
            String senha = encoder.encode(dto.senha());
            usuario = new Usuario(dto, senha);

        } else if(dto.role() == Role.COLABORADOR) {
            Usuario gestor = repository.findByEmail(dto.emailGestor())
                    .orElseThrow(() -> new UsernameNotFoundException("Gestor não foi encontrado na hora de criar"));
            String senha = encoder.encode(dto.senha());
            usuario = new Usuario(dto, senha, gestor);
        }

        repository.save(usuario);
        return ResponseEntity.ok(usuario);
    }


    @GetMapping("/usuario")
    public ResponseEntity dadosUsuario(@RequestHeader("Authorization") String bearerToken){
        String token = bearerToken.replace("Bearer ", "");
        String email = tokenService.verifcarToken(token);
        Optional<Usuario> oUsuario = repository.findByEmail(email);
        if (oUsuario.isEmpty()){
            return ResponseEntity.status(404).build();
        }
        Usuario usuario = oUsuario.get();
        if (usuario.getRole() == Role.COLABORADOR){
            List<Tarefa> tarefas = tarefaRepository.findByUsuario(usuario);
            List<Tarefa> tarefasFinalizadas = tarefas.stream().filter(t -> t.getStatus() == Status.FINALIZADO).toList();
            double total = tarefas.isEmpty() ? 0 : ((double)tarefasFinalizadas.size() / tarefas.size())*100;
            ColaboradorDTO colaboradorDTO = new ColaboradorDTO(usuario.getNome(),total, tarefasFinalizadas);
            return ResponseEntity.ok(colaboradorDTO);
        }else {
            List<Usuario> colaboradores = repository.findByGestor_Id(usuario.getId());
            GestorDTO gestorDTO = new GestorDTO(usuario.getNome(),colaboradores);
            return ResponseEntity.ok(gestorDTO);
        }

    }

}
