package com.leonardo.sistemaalumnos.controller;


import com.leonardo.sistemaalumnos.model.Curso;
import com.leonardo.sistemaalumnos.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Indicamos a Spring que esta clase funciona como una API REST
@RequestMapping("/cursos") // URL base pra todos los métodos
public class CursoController {

    // Inyectamos una dependencia de CursoService
    @Autowired
    private CursoService cursoService;

    // Método que obtiene todos los cursos
    @GetMapping // Anotación
    public List<Curso> listarTodos() {
        return cursoService.listarTodos();
    }

    // Método que busca por ID
    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtenerCurso(@PathVariable int id) { // ResponseEntity<Curso> devuelve una respuesta HTTP que puede tener un objeto Curso o un estado de error como 800, 404, 204, etc.)
        Optional<Curso> curso = cursoService.buscarPorId(id); // Método que devuelve un Optional<Curso>, que puede contener un curso, o no. Utilizamos Optional para evitar errores por valores nulos.
        return curso.map(ResponseEntity::ok) // Si curso existe, entonces devolvemos una respuesta HTTP 200 OK con el curso adentro
                .orElseGet(() -> ResponseEntity.notFound().build()); // Si el Optional está vacpio, es decir que no se encontro el curso con ese ID, ejecutamos el codigo dentro del () -> y devolvemos una respuesta HTTP con código 404 Not Found.
    }

    // Método que guarda uno nuevo
    @PostMapping
    public Curso crearCurso(@RequestBody Curso curso) {
        return cursoService.guardarCurso(curso);
    }

    // Método para actualizar curso existente
    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizarCurso(@PathVariable int id, @RequestBody Curso cursoActualizado) {
        Optional<Curso> cursoExistente = cursoService.buscarPorId(id);
        if (cursoExistente.isPresent()) {
            Curso curso = cursoExistente.get();
            curso.setAnio(cursoActualizado.getAnio());
            curso.setComision(cursoActualizado.getComision());
            curso.setTurno(cursoActualizado.getTurno());

            return ResponseEntity.ok(cursoService.guardarCurso(curso));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Método que elimina un curso por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable int id) {
        try {
            cursoService.eliminarCurso(id);
            return ResponseEntity.noContent().build(); // 204 - Eliminado correctamente
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build(); // 404 - No encontrado
        }
    }

    // Método que busca curso por año
    @GetMapping("/anio/{anio}")
    public List<Curso> buscarPorAnio(@PathVariable int anio) {
        return cursoService.buscarPorAnio(anio);
    }


    // Método que busca curso por comision
    @GetMapping("/comision/{comision}")
    public List<Curso> buscarPorComision(@PathVariable String comision) {
        return cursoService.buscarPorComision(comision);
    }

    // Método que busca curso por turno
    @GetMapping("/turno/{turno}")
    public List<Curso> buscarPorTruno(@PathVariable String turno) {
        return cursoService.buscarPorTurno(turno);
    }
}
