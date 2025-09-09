package com.pedrolucas.TestesAprendizado.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pedrolucas.TestesAprendizado.dto.UsuarioAtualizarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioCriarRequest;
import com.pedrolucas.TestesAprendizado.dto.UsuarioDetalhesResponse;
import com.pedrolucas.TestesAprendizado.service.UsuarioService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@WebMvcTest(controllers = UsuarioController.class)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private UsuarioService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void deveriaCriarUsuarioAoChamarPost() throws Exception {
        //ARRANGE
        var req = new UsuarioCriarRequest("Ana", "ana.legal@email.com");
        var res = new UsuarioDetalhesResponse(1l, "Ana", "ana.legal@email.com");
        when(service.criar(any(UsuarioCriarRequest.class))).thenReturn(res);


        //ACT
        var result = mvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nome").value("Ana"))
                .andExpect(jsonPath("$.email").value("ana.legal@email.com"))
                .andReturn();

        //ASSERT
        verify(service).criar(any(UsuarioCriarRequest.class));
    }

    @Test
    void deveriaBuscarERetornarComSucessoOUsuarioPorIdAoChamarGet() throws Exception {
        //ARRANGE
        var resp = new UsuarioDetalhesResponse(10l, "Pedro", "pedro.legal@email.com");
        when(service.buscarPorId(10l)).thenReturn(resp);

        //ACT + ASSERT
        mvc.perform(get("/usuarios/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10l))
                .andExpect(jsonPath("$.nome").value("Pedro"))
                .andExpect(jsonPath("$.email").value("pedro.legal@email.com"))
                .andReturn();

    }


    @Test
    void deveriaAtualizarOUsuarioAoChamarPut() throws Exception {
        //ARRANGE
        var req = new UsuarioAtualizarRequest("novo nome", null);
        var res = new UsuarioDetalhesResponse(5l, "novo nome", "old@email.com");
        when(service.atualizar(eq(5l), any(UsuarioAtualizarRequest.class))).thenReturn(res);

        //ACT + ASSERT
        mvc.perform(put("/usuarios/5")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("novo nome"));

    }

    @Test
    void deveriaDeletarUsuarioPorIdAoChamarDelete() throws Exception{
        //ARRANGE
        doNothing().when(service).deletar(7l);

        //ACT
        mvc.perform(delete("/usuarios/7"))
                .andExpect(status().isNoContent());

        //ASSERT
        verify(service).deletar(7l);
    }






}