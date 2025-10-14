package com.leonardo.sistemaalumnos.repository;

import com.leonardo.sistemaalumnos.model.Profesor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesorRepository extends JpaRepository<Profesor, Integer> {
    List<Profesor> findByApellido(String apellido);

    boolean existsByNombreAndApellidoAndEmail(String nombre, String apellido, String email);
}
