package com.example.ejercicio2.Controller;

import com.example.ejercicio2.Model.Categoria;
import com.example.ejercicio2.Service.CategoriaServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: indica que esta clase es un controlador REST.
// Combina @Controller + @ResponseBody, retorna JSON directamente en la respuesta HTTP.
@RestController

// @RequestMapping: define la ruta base para todos los endpoints de este controlador.
// Todos los endpoints empezarán con /api/categorias.
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaServiceImpl categoriaService;

    public CategoriaController(CategoriaServiceImpl categoriaService) {
        this.categoriaService = categoriaService;
    }

    // @GetMapping: maneja peticiones HTTP GET.
    // Retorna la lista completa de categorías.
    @GetMapping("/listar")
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    // @PostMapping: maneja peticiones HTTP POST, usado para crear recursos.
    // @RequestBody: convierte el JSON del body en un objeto Categoria.
    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Categoria categoria) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.save(categoria));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // @PutMapping: maneja peticiones HTTP PUT, usado para actualizar recursos.
    // @PathVariable: extrae el {id} de la URL y lo asigna al parámetro id.
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Categoria categoria) {
        Categoria existente = categoriaService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Categoría no encontrada");
        }
        existente.setNombre(categoria.getNombre());
        existente.setDescripcion(categoria.getDescripcion());
        return ResponseEntity.ok(categoriaService.save(existente));
    }

    // @DeleteMapping: maneja peticiones HTTP DELETE, usado para eliminar recursos.
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Categoria existente = categoriaService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Categoría no encontrada");
        }
        categoriaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}