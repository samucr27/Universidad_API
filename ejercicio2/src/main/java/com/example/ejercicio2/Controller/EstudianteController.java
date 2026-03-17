package com.example.ejercicio2.Controller;

import com.example.ejercicio2.Model.Estudiante;
import com.example.ejercicio2.Service.EstudianteServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteServiceImpl estudianteService;

    public EstudianteController(EstudianteServiceImpl estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.findAll());
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Estudiante estudiante) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.save(estudiante));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        Estudiante existente = estudianteService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Estudiante no encontrado");
        }
        existente.setNombre(estudiante.getNombre());
        existente.setCorreo(estudiante.getCorreo());
        return ResponseEntity.ok(estudianteService.save(existente));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Estudiante existente = estudianteService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Estudiante no encontrado");
        }
        estudianteService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/inscribir/{cursoId}")
    public ResponseEntity<?> inscribirCurso(@PathVariable Long id, @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.inscribirCurso(id, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}/desinscribir/{cursoId}")
    public ResponseEntity<?> desinscribirCurso(@PathVariable Long id, @PathVariable Long cursoId) {
        try {
            return ResponseEntity.ok(estudianteService.desinscribirCurso(id, cursoId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}