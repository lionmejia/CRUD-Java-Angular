package com.leonardo.sistemaalumnos.exception;

import org.springframework.http.HttpStatus; // Representa los códigos HTTP (como 200 OK, 400 Bad Request, 500 Server Error, etc.).
import org.springframework.http.ResponseEntity; // Permite construir respuestas HTTP completas (código + cuerpo).
import org.springframework.validation.FieldError; // Representa un error en un campo específico (por ejemplo: nombre vacío).
import org.springframework.web.bind.MethodArgumentNotValidException; // Se lanza cuando falla una validación con @Valid (como cuando el nombre o las notas están mal).
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// Clase manejadora de excepciones globales, esta clase mejora la forma en que se le informa al cliente sobre errores de entrada.
@RestControllerAdvice // Anotacion que convierte la clase en un manejador global de errores para todo el proyecto
public class GlobalExceptionHandler {

    // Maneja errores de validación de @Valid
    @ExceptionHandler(MethodArgumentNotValidException.class) // Indica que este metodo va a manejar cierto tipo de excepxion
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) { // El método devuelve un mapa donde la clave es el nombre del campo con error, y el valor es el mensaje de error personalizado.
        Map<String, String> errores = new HashMap<>(); // Creamos un Map para guardar todos los errores que encontremos, uno por cada campo con problema.

        // Recorremos todos los campos que tienen errores
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errores.put(error.getField(), error.getDefaultMessage());
        }

        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST); // Devolvemos el mapa de errores con el código HTTP 400 - Bad Request
    }

    // (Opcional) Otros errores generales
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleOtherExceptions(Exception ex) {
        return new ResponseEntity<>("Error: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
