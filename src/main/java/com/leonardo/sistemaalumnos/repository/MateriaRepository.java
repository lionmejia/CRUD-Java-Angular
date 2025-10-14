/*
 * Al extender JpaRepository nos da todos los métodos CRUD básicos (findAll, findById, save, deleteById, etc.).
 */

package com.leonardo.sistemaalumnos.repository;

import com.leonardo.sistemaalumnos.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Integer> { // Indicamos con que entidad y que tipo de ID vamos a trabajar
    // Métodos personalizado para buscar por nombre de materia
    Optional<Materia> findByNombre(String nombre);
    List<Materia> findByNombreContainingIgnoreCase(String nombre);
}