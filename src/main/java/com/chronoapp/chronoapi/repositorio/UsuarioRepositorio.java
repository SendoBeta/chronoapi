package com.chronoapp.chronoapi.repositorio;

import com.chronoapp.chronoapi.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

// Repositorio que maneja las operaciones de BD para Usuario
// JpaRepository ya incluye save(), findById(), findAll(), delete() automáticamente
@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    // Busca un usuario por su correo (para el login)
    Optional<Usuario> findByCorreo(String correo);

    // Verifica si ya existe un correo registrado (para el registro)
    boolean existsByCorreo(String correo);
}