package com.leonardo.sistemaalumnos.controller;

import com.leonardo.sistemaalumnos.dto.MateriaDTO;
import com.leonardo.sistemaalumnos.model.Materia;
import com.leonardo.sistemaalumnos.service.MateriaService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/materias")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    // Obtener todas las materias (ADMIN y ALUMNO)
    @PreAuthorize("hasAnyAuthority('ADMIN','ALUMNO')")
    @GetMapping
    public List<MateriaDTO> listarTodas() {
        return materiaService.listarTodas()
                .stream()
                .map(MateriaDTO::new)
                .toList();
    }

    // Obtener materia por ID (ADMIN y ALUMNO)
    @PreAuthorize("hasAnyAuthority('ADMIN','ALUMNO')")
    @GetMapping("/{id}")
    public ResponseEntity<Materia> buscarPorId(@PathVariable Integer id) {
        return materiaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Crear nueva materia (solo ADMIN)
    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public ResponseEntity<?> crearMateria(@Valid @RequestBody Materia materia) {
        try {
            Materia creada = materiaService.guardarMateria(materia);
            return ResponseEntity.status(HttpStatus.CREATED).body(creada);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Actualizar materia (solo ADMIN)
    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Materia> actualizar(@PathVariable Integer id, @Valid @RequestBody Materia materia) {
        if (materiaService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        materia.setId(id);
        return ResponseEntity.ok(materiaService.guardarMateria(materia));
    }

    // Eliminar materia (solo ADMIN)
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            materiaService.eliminarMateria(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    // Buscar materia por nombre (ADMIN y ALUMNO)
    @PreAuthorize("hasAnyAuthority('ADMIN','ALUMNO')")
    @GetMapping("/nombre/{nombre}")
    public List<Materia> buscarPorNombre(@PathVariable String nombre) {
        return materiaService.buscarPorNombre(nombre);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countMaterias() {
        long total = materiaService.countMaterias();
        return ResponseEntity.ok(total);
    }
}
