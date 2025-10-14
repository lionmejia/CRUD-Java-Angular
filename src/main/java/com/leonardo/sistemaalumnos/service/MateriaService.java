package com.leonardo.sistemaalumnos.service;

import com.leonardo.sistemaalumnos.model.Materia;
import com.leonardo.sistemaalumnos.repository.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaService {
    @Autowired
    private MateriaRepository materiaRepository;

    // Método que devuelve todas las materias
    public List<Materia> listarTodas() {
        return materiaRepository.findAll();
    }

    // Método que devuelve una materia por ID
    public Optional<Materia> buscarPorId(Integer id) {
        return materiaRepository.findById(id);
    }

    // Método que guarda una nueva materia o actualiza una existente
    public Materia guardarMateria(Materia materia) {
        Optional<Materia> existente = materiaRepository.findByNombre(materia.getNombre());
        if (existente.isPresent()) {
            throw new RuntimeException("Ya existe una materia con el nombre: " + materia.getNombre());
        }
        return materiaRepository.save(materia);
    }

    // Método que elimina una materia por su ID
    public void eliminarMateria(Integer id) {
        if (materiaRepository.existsById(id)) {
            materiaRepository.deleteById(id);
        } else {
            throw new RuntimeException("La materia con ID " + id + " no existe.");
        }
    }

    // Método que busca materias por su nombre
    public List<Materia> buscarPorNombre(String nombre) {
        return materiaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public long countMaterias() {
        return materiaRepository.count();
    }
}
