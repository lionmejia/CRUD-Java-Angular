/*
 * Al extender JpaRepository nos da todos los métodos CRUD básicos (findAll, findById, save, deleteById, etc.).
 */

package com.leonardo.sistemaalumnos.repository;

import com.leonardo.sistemaalumnos.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Integer> { // Indicamos con que entidad y que tipo de ID vamos a trabajar
    // Método personalizado para buscar por nombre de materia
    List<Materia> findByNombre(String nombre);
}