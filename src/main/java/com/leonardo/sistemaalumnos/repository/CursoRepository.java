/*
 * En esta interfaz extendemos JpaRepository que nos da acceso a métodos CRUD sin que lo implementemos a mano. Ejemplo:
 * findAll()
 * findById()
 * save(curso)
 * deleteById(id)
 * */

package com.leonardo.sistemaalumnos.repository;

import com.leonardo.sistemaalumnos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Declaramos la interfaz como un repositorio.
public interface CursoRepository extends JpaRepository<Curso, Integer> { // Trabajamos con la entidad Curso y el tipo de nuestro ID es Integer

    // Métodos personalizados
    List<Curso> findByAnio(int anio);

    List<Curso> findByComision(String comision);

    List<Curso> findByTurno(String turno);
}
