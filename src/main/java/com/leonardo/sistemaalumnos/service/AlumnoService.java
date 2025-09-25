// Esta capa se encarga de la lógica del negocio, es decir, las operaciones que querés hacer con los datos: agregar, listar, eliminar alumnos, etc.

package com.leonardo.sistemaalumnos.service;

import com.leonardo.sistemaalumnos.model.Alumno;
import com.leonardo.sistemaalumnos.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;

    // Obtener todos los alumnos
    public List<Alumno> obtenerTodos() {
        return alumnoRepository.findAll();
    }

    // Obtener un alumno por legajo
    public Optional<Alumno> obtenerPorLegajo(Integer legajo) {
        return alumnoRepository.findById(legajo);
    }

    // Crear un nuevo alumno
    public Alumno crearAlumno(Alumno alumno) {
        // 1️⃣ Verifica si ya existe un alumno con ese legajo en la base de datos
        if (alumnoRepository.existsById(alumno.getLegajo())) {
            // 2️⃣ Si ya existe, lanza una excepción y corta la ejecución
            throw new RuntimeException("El legajo " + alumno.getLegajo() + " ya existe ");
        }
        // 3️⃣ Si no existe, guarda el nuevo alumno en la base de datos
        return alumnoRepository.save(alumno);
    }

    // Actualizar un alumno existente
    public Alumno actualizarAlumno(Integer legajo, Alumno datos) {
        // 1️⃣ Busca al alumno por legajo en la base de datos
        Alumno existente = alumnoRepository.findById(legajo)
                .orElseThrow(() -> new RuntimeException("Alumno con legajo " + legajo + " no encontrado"));

        // 2️⃣ Actualiza los campos del alumno encontrado con los nuevos datos
        existente.setNombre(datos.getNombre());
        existente.setNota1(datos.getNota1());
        existente.setNota2(datos.getNota2());

        // 3️⃣ Guarda el alumno actualizado en la base de datos
        return alumnoRepository.save(existente);
    }

    // Eliminar un alumno por legajo
    public void eliminarAlumno(Integer legajo) {
        alumnoRepository.deleteById(legajo);
    }

    public long countAlumnos() {
        return alumnoRepository.count();
    }

}
