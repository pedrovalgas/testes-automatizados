package com.pedrolucas.TestesAprendizado.service;

import com.pedrolucas.TestesAprendizado.dto.UsuarioAtualizarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioCriarRequest;
import com.pedrolucas.TestesAprendizado.model.Usuario;
import com.pedrolucas.TestesAprendizado.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void deveriaCriarESalvarUsuario(){
        //ARRANGE
        var dto = new UsuarioCriarRequest("Pedro", "pedro.legal@email.com");
        var saved = new Usuario(dto);
        saved.setId(1l);
        when(repository.save(any(Usuario.class))).thenReturn(saved);

        //ACT
        var result = repository.save(saved);

        //ASSERT
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNome()).isEqualTo("Pedro");
        assertThat(result.getEmail()).isEqualTo("pedro.legal@email.com");
        verify(repository).save(any(Usuario.class));
    }

    @Test
    void deveriaBuscarUsuarioPorIdERetornar(){
        //ARRANGE
        var dto = new UsuarioCriarRequest("Pedro", "pedro.legal@email.com");
        var entity = new Usuario(dto);
        entity.setId(1l);
        when(repository.findById(1l)).thenReturn(Optional.of(entity));

        //ACT
        var result = service.buscarPorId(1l);

        //ASSERT
        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.nome()).isEqualTo("Pedro");
        assertThat(result.email()).isEqualTo("pedro.legal@email.com");
    }

    @Test
    void deveriaLancarExceptionQuandoBuscarPorIdInvalido(){
        //ARRANGE
        when(repository.findById(999l)).thenReturn(Optional.empty());

        //ACT + ASSERT
        assertThatThrownBy(() -> service.buscarPorId(999l))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Usuario não encontrado");
    }

    @Test
    void deveriaAtualizarUsuario(){
        //ARRANGE
        var dto = new UsuarioCriarRequest("Pedro", "old@email.com");
        var existente = new Usuario(dto);
        existente.setId(5l);
        when(repository.findById(5l)).thenReturn(Optional.of(existente));

        var dtoNovo = new UsuarioAtualizarRequest(null, "pedro.legal@email.com");

        //ACT
        var result = service.atualizar(5l, dtoNovo);

        //ASSERT
        assertThat(result.id()).isEqualTo(5l);
        assertThat(result.nome()).isEqualTo("Pedro");
        assertThat(result.email()).isEqualTo("pedro.legal@email.com");
        verify(repository).save(argThat(u ->
                u.getId().equals(5L) &&
                        "Pedro".equals(u.getNome()) &&
                        "pedro.legal@email.com".equals(u.getEmail())
        ));
    }

    @Test
    void deveriaDeletarUsuario(){
        //ACT
        service.deletar(7l);

        //ASSERT
        verify(repository).deleteById(7l);
    }


}