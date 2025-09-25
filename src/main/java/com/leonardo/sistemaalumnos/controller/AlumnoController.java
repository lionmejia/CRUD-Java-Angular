package com.leonardo.sistemaalumnos.controller;

import com.leonardo.sistemaalumnos.model.Alumno;
import com.leonardo.sistemaalumnos.service.AlumnoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    // 1. Obtener todos los alumnos
    @GetMapping
    public List<Alumno> listarAlumnos() {
        return alumnoService.obtenerTodos();
    }

    // 2. Crear nuevo alumno
    @PreAuthorize("hasAuthority('ADMIN')") // Solo rol ADMIN pueden acceder este método
    @PostMapping
    public ResponseEntity<?> crearAlumno(@Valid @RequestBody Alumno alumno) {
        try {
            Alumno creado = alumnoService.crearAlumno(alumno);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (RuntimeException e) {
            // Devuelve JSON con mensaje de error, para que Angular lo pueda mostrar
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // 3. Actualizar alumno existente
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{legajo}")
    public ResponseEntity<?> actualizarAlumno(@PathVariable Integer legajo,
            @Valid @RequestBody Alumno alumno) {
        try {
            Alumno actualizado = alumnoService.actualizarAlumno(legajo, alumno);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // 4. Buscar alumno por legajo
    @GetMapping("/{legajo}")
    public ResponseEntity<Alumno> obtenerPorLegajo(@PathVariable Integer legajo) {
        return alumnoService.obtenerPorLegajo(legajo)
                .map(ResponseEntity::ok) // si el Optional tiene alumno, devuelve HTTP 200 OK con el alumno en JSON.
                .orElse(ResponseEntity.notFound().build()); // si no encuentra alumno, devuelve HTTP 404 Not Found sin
                                                            // body.
    }

    // 5. Eliminar alumno por legajo
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{legajo}")
    public ResponseEntity<Void> eliminarAlumno(@PathVariable Integer legajo) {
        alumnoService.eliminarAlumno(legajo);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    // Contar todos los alumnos
    @GetMapping("/count")
    public ResponseEntity<Long> countAlumnos() {
        long total = alumnoService.countAlumnos();
        return ResponseEntity.ok(total);
    }

}
