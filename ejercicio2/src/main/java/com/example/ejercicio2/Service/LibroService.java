package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Libro;
import java.util.List;

public interface LibroService {

    List<Libro> findAll();
    Libro findById(Long id);
    Libro save(Libro libro);
    Libro update(Long id, Libro libro);
    void deleteById(Long id);
    List<Libro> findByAutor(String autor);
    List<Libro> findByTituloContaining(String titulo);
    List<Libro> findByCategoriaId(Long categoriaId);
    List<Libro> findByAnioPublicacion(int anio);
    List<Libro> findByAutorOrdenado(String autor);
    List<Libro> findAllOrdenadosPorTitulo();
}