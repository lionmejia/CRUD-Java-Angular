/* Entidad principal, Representa un alumno con sus atributos (nombre, legajo, nota1, nota2).
Usa anotaciones como @Entity, @Id, @NotBlank, @Min, etc. para definir la estructura y validaciones.*/

package com.leonardo.sistemaalumnos.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity // Indicamos a Spring Boot y JPA que esta clase representa una tabla en la base
        // de datos.
@Table(name = "alumnos") // Opcional, se usa para definir el nombre de la tabla.
public class Alumno {

    // Indica cuál atributo será la clave primaria de la tabla. En este caso es
    // legajo. Se usa para identificar cada fila.
    @Id
    private int legajo;

    @NotBlank(message = "El nombre no puede estar vacío") // Validamos que el nombre no sea nulo ni esté vacío.
    private String nombre;

    // Validamos que las notas estén entre 0 y 10
    @Min(value = 0, message = "La nota mínima de la nota 1 es 0")
    @Max(value = 10, message = "La nota máxima de la nota 1 es 10")
    private double nota1;

    @Min(value = 0, message = "La nota mínima de la nota 2 es 0")
    @Max(value = 10, message = "La nota máxima de la nota 2 es 10")
    private double nota2;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    // @JsonIgnore
    @JsonBackReference(value = "curso-alumnos")
    private Curso curso;

    // Constructor vacío obligatorio para que JPA pueda crear objetos
    // automáticamente desde la base de datos.
    public Alumno() {
    }

    // Constructor completo
    public Alumno(int legajo, String nombre, double nota1, double nota2) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    // Constructor completo con curso añadido para agregar directamente.
    public Alumno(int legajo, String nombre, double nota1, double nota2, Curso curso) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.curso = curso;
    }

    // Todos los Getters/Setters son necesarios para que Spring y JPA accedan y
    // modifiquen los datos de los alumnos.
    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
}
