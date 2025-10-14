package com.leonardo.sistemaalumnos.controller;

import com.leonardo.sistemaalumnos.model.Profesor;
import com.leonardo.sistemaalumnos.service.ProfesorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    // GET /profesores
    // ✅ Accesible para ADMIN y ALUMNO (todos pueden ver la lista)
    @PreAuthorize("hasAnyAuthority('ADMIN', 'ALUMNO')")
    @GetMapping
    public List<Profesor> listarTodos() {
        return profesorService.listarTodos();
    }

    // GET /profesores/{id}
    // ✅ Accesible para ADMIN y ALUMNO (ver detalle)
    @PreAuthorize("hasAnyAuthority('ADMIN', 'ALUMNO')")
    @GetMapping("/{id}")
    public ResponseEntity<Profesor> buscarPorId(@PathVariable Integer id) {
        return profesorService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar materia por nombre (ADMIN y ALUMNO)
    @PreAuthorize("hasAnyAuthority('ADMIN','ALUMNO')")
    @GetMapping("/apellido/{apellido}")
    public List<Profesor> buscarPorApellido(@PathVariable String apellido) {
        return profesorService.buscarPorApellido(apellido);
    }

    // POST /profesores
    // ✅ Solo ADMIN puede crear profesores
    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public ResponseEntity<?> crearProfesor(@Valid @RequestBody Profesor profesor) {
        try {
            Profesor creado = profesorService.guardarProfesor(profesor);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    // PUT /profesores/{id}
    // ✅ Solo ADMIN puede actualizar profesores
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Profesor> actualizar(@PathVariable Integer id, @Valid @RequestBody Profesor profesor) {
        if (!profesorService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        profesor.setId(id);
        return ResponseEntity.ok(profesorService.guardarProfesor(profesor));
    }

    // DELETE /profesores/{id}
    // ✅ Solo ADMIN puede eliminar profesores
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        try {
            profesorService.eliminarProfesor(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countProfesores() {
        long total = profesorService.countProfesores();
        return ResponseEntity.ok(total);
    }

}
