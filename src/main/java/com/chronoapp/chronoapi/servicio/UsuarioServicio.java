package com.chronoapp.chronoapi.servicio;

import com.chronoapp.chronoapi.modelo.Usuario;
import com.chronoapp.chronoapi.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

// Clase de servicio que contiene la lógica de negocio
@Service
public class UsuarioServicio {

    // Inyección automática del repositorio
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    // ── REGISTRO ──────────────────────────────────────────────────────────
    public String registrar(Usuario usuario) {

        // Verifica si el correo ya está registrado
        if (usuarioRepositorio.existsByCorreo(usuario.getCorreo())) {
            return "ERROR: El correo ya está registrado en ChronoApp";
        }

        // Guarda el nuevo usuario en la BD
        usuarioRepositorio.save(usuario);
        return "Registro exitoso. Bienvenido a ChronoApp, " + usuario.getNombre();
    }

    // ── LOGIN ─────────────────────────────────────────────────────────────
    public String login(String correo, String contrasena) {

        // Busca el usuario por correo en la BD
        Optional<Usuario> usuarioOpt = usuarioRepositorio.findByCorreo(correo);

        // Si no existe el correo
        if (usuarioOpt.isEmpty()) {
            return "ERROR: Correo no registrado en ChronoApp";
        }

        Usuario usuario = usuarioOpt.get();

        // Verifica si la contraseña es correcta
        if (!usuario.getContrasena().equals(contrasena)) {
            return "ERROR: Contraseña incorrecta";
        }

        // Autenticación exitosa
        return "Autenticación satisfactoria. Bienvenido, " + usuario.getNombre();
    }
}