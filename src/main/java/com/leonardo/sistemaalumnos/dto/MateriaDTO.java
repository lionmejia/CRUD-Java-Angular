// MateriaDTO.java
package com.leonardo.sistemaalumnos.dto;

import com.leonardo.sistemaalumnos.model.Curso;
import com.leonardo.sistemaalumnos.model.Materia;

public class MateriaDTO {
    private Integer id;
    private String nombre;
    private Curso curso;
    private ProfesorDTO profesor;

    public MateriaDTO(Materia materia) {
        this.id = materia.getId();
        this.nombre = materia.getNombre();
        this.curso = materia.getCurso();
        this.profesor = materia.getProfesor() != null ? new ProfesorDTO(materia.getProfesor()) : null;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Curso getCurso() {
        return curso;
    }

    public ProfesorDTO getProfesor() {
        return profesor;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void setProfesor(ProfesorDTO profesor) {
        this.profesor = profesor;
    }
}
