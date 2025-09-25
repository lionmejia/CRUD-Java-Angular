package com.leonardo.sistemaalumnos.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "materia")
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Genera el ID automáticamente
    private Integer id;

    @NotBlank(message = "El nombre de la materia no puede estar vacío")
    private String nombre;

    // Relación con Curso: muchas materias pueden pertenecer a un curso
    @ManyToOne
    @JoinColumn(name = "curso_id")
    @JsonBackReference(value = "curso-materias") // Evita ciclos al serializar JSON
    private Curso curso;

    // Relación con Profesor: muchas materias pueden ser dictadas por un profesor
    @ManyToOne
    @JoinColumn(name = "profesor_id")
    @JsonBackReference(value = "profesor-materias")
    private Profesor profesor;

    // Constructor vacío (obligatorio para JPA)
    public Materia() {
    }

    // Constructor con nombre y curso
    public Materia(String nombre, Curso curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    // Constructor con nombre y profesor
    public Materia(String nombre, Profesor profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
    }

    // Constructor completo con nombre, curso y profesor
    public Materia(String nombre, Curso curso, Profesor profesor) {
        this.nombre = nombre;
        this.curso = curso;
        this.profesor = profesor;
    }

    // Getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }
}
