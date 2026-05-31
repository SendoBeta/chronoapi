package com.chronoapp.chronoapi.modelo;

import jakarta.persistence.*;

// Entidad que representa la tabla usuarios en la BD
@Entity
@Table(name = "usuarios")
public class Usuario {

    // Llave primaria con autoincremento
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private int idUsuario;

    // Nombre del usuario
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    // Correo único que sirve como identificador de login
    @Column(name = "correo", nullable = false, unique = true, length = 150)
    private String correo;

    // Contraseña del usuario
    @Column(name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    // Constructor vacío requerido por JPA
    public Usuario() {}

    // Constructor con parámetros
    public Usuario(String nombre, String correo, String contrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    // Getters y Setters
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}