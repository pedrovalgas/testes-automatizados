package com.pedrolucas.TestesAprendizado.model;

import com.pedrolucas.TestesAprendizado.dto.UsuarioAtualizarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioCriarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioDetalhesResponse;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    public void atualizarUsuario(UsuarioAtualizarRequest dto){
        if (dto.nome() != null){
            this.nome = dto.nome();
        }
        if (dto.email() != null){
            this.email = dto.email();
        }
    }


    public Usuario(UsuarioCriarRequest dto){
        this.nome = dto.nome();
        this.email = dto.email();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
