package com.chronoapp.chronoapi.controlador;

import com.chronoapp.chronoapi.modelo.Usuario;
import com.chronoapp.chronoapi.servicio.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

// Controlador REST que expone los endpoints de la API
@RestController
@RequestMapping("/api/auth")
public class UsuarioControlador {

    // Inyección automática del servicio
    @Autowired
    private UsuarioServicio usuarioServicio;

    // ── ENDPOINT REGISTRO ─────────────────────────────────────────────────
    // POST http://localhost:8080/api/auth/registro
    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestBody Usuario usuario) {

        // Valida que los campos no estén vacíos
        if (usuario.getNombre() == null || usuario.getNombre().isEmpty() ||
                usuario.getCorreo() == null || usuario.getCorreo().isEmpty() ||
                usuario.getContrasena() == null || usuario.getContrasena().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("ERROR: Todos los campos son obligatorios");
        }

        // Llama al servicio de registro
        String resultado = usuarioServicio.registrar(usuario);

        // Si hay error devuelve 400, si no devuelve 201 (creado)
        if (resultado.startsWith("ERROR")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(resultado);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
    }

    // ── ENDPOINT LOGIN ────────────────────────────────────────────────────
    // POST http://localhost:8080/api/auth/login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> credenciales) {

        // Extrae correo y contraseña del cuerpo de la petición
        String correo     = credenciales.get("correo");
        String contrasena = credenciales.get("contrasena");

        // Valida que los campos no estén vacíos
        if (correo == null || correo.isEmpty() ||
                contrasena == null || contrasena.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("ERROR: Correo y contraseña son obligatorios");
        }

        // Llama al servicio de login
        String resultado = usuarioServicio.login(correo, contrasena);

        // Si hay error devuelve 401 (no autorizado), si no devuelve 200 (ok)
        if (resultado.startsWith("ERROR")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(resultado);
        }
        return ResponseEntity.status(HttpStatus.OK).body(resultado);
    }

    // ── ENDPOINT DE PRUEBA ────────────────────────────────────────────────
    // GET http://localhost:8080/api/auth/estado
    @GetMapping("/estado")
    public ResponseEntity<String> estado() {
        return ResponseEntity.ok("ChronoApp API está funcionando correctamente");
    }
}