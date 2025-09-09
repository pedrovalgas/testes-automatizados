package com.pedrolucas.TestesAprendizado.controller;

import com.pedrolucas.TestesAprendizado.dto.UsuarioAtualizarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioCriarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioDetalhesResponse;
import com.pedrolucas.TestesAprendizado.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UsuarioDetalhesResponse> criarUsuario(@Valid @RequestBody UsuarioCriarRequest dto){
        return ResponseEntity.ok(service.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDetalhesResponse>> listarTodosOsUsuarios(){
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDetalhesResponse> buscarUsuarioPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDetalhesResponse> atualizarUsuarioPorId(@PathVariable Long id, @RequestBody UsuarioAtualizarRequest dto){
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuarioPorId(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
