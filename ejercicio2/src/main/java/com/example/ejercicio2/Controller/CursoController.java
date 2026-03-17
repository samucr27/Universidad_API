package com.example.ejercicio2.Controller;

import com.example.ejercicio2.Model.Curso;
import com.example.ejercicio2.Service.CursoServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoServiceImpl cursoService;

    public CursoController(CursoServiceImpl cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.findAll());
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Curso curso) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.save(curso));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        Curso existente = cursoService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Curso no encontrado");
        }
        existente.setNombre(curso.getNombre());
        existente.setCreditos(curso.getCreditos());
        return ResponseEntity.ok(cursoService.save(existente));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Curso existente = cursoService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Curso no encontrado");
        }
        cursoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}