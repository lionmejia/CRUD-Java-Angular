package com.leonardo.sistemaalumnos.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID autoincremental
    private int id;

    @Min(value = 1, message = "El año de cursada como mínimo es 1°")
    @Max(value = 5, message = "El año de cursada como máximo es 5°")
    @NotNull(message = "El año no puede estar vacío")
    private int anio;

    @NotBlank(message = "La comisión no puede estar vacía")
    private String comision;

    @NotBlank(message = "El turno no puede estar vacío")
    private String turno;

    // Relación con Alumno: un curso tiene muchos alumnos
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "curso-alumnos")
    private List<Alumno> alumnos;

    // Relación con Materia: un curso tiene muchas materias
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "curso-materias")
    private List<Materia> materias;

    // Getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getComision() {
        return comision;
    }

    public void setComision(String comision) {
        this.comision = comision;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public List<Alumno> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
    }

    public List<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(List<Materia> materias) {
        this.materias = materias;
    }

    // Constructores
    public Curso() {
        // Constructor vacío necesario para JPA
    }

    public Curso(int anio, String comision, String turno) {
        this.anio = anio;
        this.comision = comision;
        this.turno = turno;
    }
}
