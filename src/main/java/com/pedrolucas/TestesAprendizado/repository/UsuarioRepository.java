package com.pedrolucas.TestesAprendizado.repository;

import com.pedrolucas.TestesAprendizado.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
