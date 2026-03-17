package com.example.ejercicio2.Controller;

import com.example.ejercicio2.Model.Libro;
import com.example.ejercicio2.Service.LibroServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroServiceImpl libroService;

    public LibroController(LibroServiceImpl libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(libroService.findAll());
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Libro libro) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(libroService.save(libro));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Libro libro) {
        Libro existente = libroService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }
        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setAnioPublicacion(libro.getAnioPublicacion());
        existente.setCategoria(libro.getCategoria());
        return ResponseEntity.ok(libroService.save(existente));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Libro existente = libroService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }
        libroService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}