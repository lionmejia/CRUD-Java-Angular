/* Este archivo se encarga de manejar el acceso a la base de datos.
 * Tambien es el puente entre nuestra app y la base de datos sin escribir SQL manualmente.
 * Es una interfaz que extiende JpaRepository.
 * Tambien se encarga de todas las operaciones CRUD sobre la tabla alumnos.
 * No tiene lógica explícita: Spring genera automáticamente métodos como findAll(), findById(), save(), deleteById().
 * Tambien nos pernmite definir consultas personalizadas si lo necesitamos (por ejemplo: buscar alumnos por nombre o por promedio).
 * */
package com.leonardo.sistemaalumnos.repository;

import com.leonardo.sistemaalumnos.model.Alumno; // Importa la clase Alumno, que es la entidad JPA con la que vamos a trabajar en este repositorio.
import org.springframework.data.jpa.repository.JpaRepository; // Importa la interfaz JpaRepository, que proporciona los métodos CRUD listos para usar (como save(), findAll(), deleteById(), etc).
import org.springframework.stereotype.Repository; // Importa la anotación @Repository, que marca esta clase como componente de acceso a datos.

// Alumno es la entidad que gestionamos y Integer el tipo de dato de nuestra clave primaria (legajo)
@Repository // Declara explícitamente que esta interfaz es un repositorio.
public interface AlumnoRepository extends JpaRepository<Alumno, Integer> { // Extendemos JpaRepository.
    // Podés agregar métodos personalizados si querés, por ejemplo:
    // List<Alumno> findByNombre(String nombre);
}
