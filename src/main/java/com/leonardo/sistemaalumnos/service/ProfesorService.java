package com.leonardo.sistemaalumnos.service;

import com.leonardo.sistemaalumnos.model.Profesor;
import com.leonardo.sistemaalumnos.repository.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    // Método para tener todos los profesores
    public List<Profesor> listarTodos() {
        return profesorRepository.findAll();
    }

    // Método para buscar un profesor por ID
    public Optional<Profesor> buscarPorId(Integer id) {
        return profesorRepository.findById(id);
    }

    // Método para guardar (crear o actualizar) un profesor
    public Profesor guardarProfesor(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    // Método para eliminar un profesor
    public void eliminarProfesor(Integer id) {
        if (profesorRepository.existsById(id)) {
            profesorRepository.deleteById(id);
        } else {
            throw new RuntimeException("El profesor con ID " + id + " no existe.");
        }
    }

    public long countProfesores() {
        return profesorRepository.count();
    }
}
