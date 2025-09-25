package com.leonardo.sistemaalumnos.service;

import com.leonardo.sistemaalumnos.model.Curso;
import com.leonardo.sistemaalumnos.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Indicamos que la clase es un servicio de Spring
public class CursoService {

    @Autowired // Inyectamos la dependencia cursoRepository
    private CursoRepository cursoRepository;

    // Método que devuelve todos los cursos
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    // Método que devuelve el curso por ID
    public Optional<Curso> buscarPorId(Integer id) { // Utilizamos Integer por si los IDs son null
        return cursoRepository.findById(id);
    }

    // Método que guarda un nuevo curso o actualiza uno existente
    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    // Método que elimina un curso de la base de datos según su ID
    public void eliminarCurso(Integer id) {
        if (cursoRepository.existsById(id)) {
            cursoRepository.deleteById(id);
        } else {
            throw new RuntimeException("El curso con ID " + id + " no existe."); // Lanzamos una excepción (un error).
        }
    }

    // Método que busca cursos por año
    public List<Curso> buscarPorAnio(int anio) {
        return cursoRepository.findByAnio(anio);
    }

    // Método que busca cursos por comisión
    public List<Curso> buscarPorComision(String comision) {
        return cursoRepository.findByComision(comision);
    }

    // Método que busca cursos por turno
    public List<Curso> buscarPorTurno(String turno) {
        return cursoRepository.findByTurno(turno);
    }
}
