package com.pedrolucas.TestesAprendizado.service;

import com.pedrolucas.TestesAprendizado.dto.UsuarioAtualizarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioCriarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioDetalhesResponse;
import com.pedrolucas.TestesAprendizado.model.Usuario;
import com.pedrolucas.TestesAprendizado.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository repository;


    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public UsuarioDetalhesResponse criar(UsuarioCriarRequest dto){
        var usuario = new Usuario(dto);
        repository.save(usuario);
        return new UsuarioDetalhesResponse(usuario);
    }

    public List<UsuarioDetalhesResponse> listarTodos() {
        return repository.findAll()
                .stream()
                .map(UsuarioDetalhesResponse::new)
                .toList();
    }

    public UsuarioDetalhesResponse buscarPorId(Long id){
        var usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
        return new UsuarioDetalhesResponse(usuario);
    }

    public UsuarioDetalhesResponse atualizar(Long id, UsuarioAtualizarRequest dto){
        var usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
        usuario.atualizarUsuario(dto);
        repository.save(usuario);
        return new UsuarioDetalhesResponse(usuario);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }


}
