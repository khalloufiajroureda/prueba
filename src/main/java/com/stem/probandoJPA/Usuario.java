package com.stem.probandoJPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // Marca esta clase como una entidad JPA
@Table(name = "usuarios") // Le da un nombre específico a la tabla en la BD
public class Usuario {

    @Id // Este campo será la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID autoincremental generado por la BD

    @Column(nullable = false) // Esta columna no puede ser null
    private String nombre;

    @Column(unique = true, length = 100)
    private String email; // Esta columna debe ser única y tiene longitud máxima de 100 caracteres

    // Constructor vacío (obligatorio para JPA)
    public Usuario() {
    }

    // Constructor con parámetros (útil para crear usuarios rápido)
    public Usuario(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    // Getters y setters (necesarios para que JPA pueda acceder a los campos)
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}