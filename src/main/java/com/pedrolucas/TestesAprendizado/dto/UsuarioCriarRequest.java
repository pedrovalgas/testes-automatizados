package com.pedrolucas.TestesAprendizado.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record UsuarioCriarRequest(
        @NotNull
        String nome,

        @Email
        @NotNull
        String email) {
}
