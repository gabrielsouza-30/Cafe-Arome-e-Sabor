package com.CafeAromaESabor.CafeAromaESabor.repository;

import com.CafeAromaESabor.CafeAromaESabor.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsuario(String usuario);
    Optional<Usuario> findByNomeContainingIgnoreCase(String nome);
}
