package com.pedrolucas.TestesAprendizado.dto;

import com.pedrolucas.TestesAprendizado.model.Usuario;

import java.util.List;

public record UsuarioDetalhesResponse(Long id, String nome, String email) {
    public UsuarioDetalhesResponse(Usuario usuario) {
        this(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }
}
