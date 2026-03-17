package com.example.ejercicio2.Controller;

import com.example.ejercicio2.Model.PerfilUsuario;
import com.example.ejercicio2.Service.PerfilUsuarioServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController: indica que esta clase es un controlador REST.
@RestController

// @RequestMapping: define la ruta base para todos los endpoints de este controlador.
@RequestMapping("/api/perfiles")
public class PerfilUsuarioController {

    private final PerfilUsuarioServiceImpl perfilUsuarioService;

    public PerfilUsuarioController(PerfilUsuarioServiceImpl perfilUsuarioService) {
        this.perfilUsuarioService = perfilUsuarioService;
    }

    // @GetMapping: maneja peticiones HTTP GET.
    // Retorna la lista completa de perfiles con su usuario asociado.
    @GetMapping("/listar")
    public ResponseEntity<List<PerfilUsuario>> listar() {
        return ResponseEntity.ok(perfilUsuarioService.findAll());
    }

    // @PostMapping: maneja peticiones HTTP POST, usado para crear recursos.
    // @RequestBody: convierte el JSON del body en un objeto PerfilUsuario.
    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody PerfilUsuario perfil) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(perfilUsuarioService.save(perfil));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // @PutMapping: maneja peticiones HTTP PUT, usado para actualizar recursos.
    // @PathVariable: extrae el {id} de la URL.
    // Llama a update() en lugar de save() para evitar la validación de usuario duplicado.
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody PerfilUsuario perfil) {
        PerfilUsuario existente = perfilUsuarioService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Perfil no encontrado");
        }
        existente.setDocumento(perfil.getDocumento());
        existente.setTelefono(perfil.getTelefono());
        return ResponseEntity.ok(perfilUsuarioService.update(id, existente));
    }

    // @DeleteMapping: maneja peticiones HTTP DELETE, usado para eliminar recursos.
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        PerfilUsuario existente = perfilUsuarioService.findById(id);
        if (existente == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Perfil no encontrado");
        }
        perfilUsuarioService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}