package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Categoria;
import com.example.ejercicio2.Model.Libro;
import com.example.ejercicio2.Repository.CategoriaRepository;
import com.example.ejercicio2.Repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;
    private final CategoriaRepository categoriaRepository;

    // Libro tiene relación ManyToOne con Categoria, por eso se inyecta
    // también el CategoriaRepository para validar que la categoría exista.
    public LibroServiceImpl(LibroRepository libroRepository,
                            CategoriaRepository categoriaRepository) {
        this.libroRepository = libroRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    @Override
    public Libro findById(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    @Override
    public Libro save(Libro libro) {
        if (libro.getCategoria() == null || libro.getCategoria().getId() == null) {
            throw new RuntimeException("El libro debe tener una categoría asignada");
        }
        // Busca la categoria completa en la BD y la asigna al libro (relación ManyToOne)
        Categoria categoria = categoriaRepository.findById(libro.getCategoria().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        libro.setCategoria(categoria);
        return libroRepository.save(libro);
    }

    @Override
    public Libro update(Long id, Libro libroActualizado) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + id));
        libro.setTitulo(libroActualizado.getTitulo());
        libro.setAutor(libroActualizado.getAutor());
        libro.setAnioPublicacion(libroActualizado.getAnioPublicacion());
        if (libroActualizado.getCategoria() != null && libroActualizado.getCategoria().getId() != null) {
            // Actualiza la categoria del libro validando que exista (relación ManyToOne)
            Categoria categoria = categoriaRepository.findById(libroActualizado.getCategoria().getId())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
            libro.setCategoria(categoria);
        }
        return libroRepository.save(libro);
    }

    @Override
    public void deleteById(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado con id: " + id);
        }
        libroRepository.deleteById(id);
    }

    @Override
    public List<Libro> findByAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }

    @Override
    public List<Libro> findByTituloContaining(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @Override
    public List<Libro> findByCategoriaId(Long categoriaId) {
        return libroRepository.findByCategoriaId(categoriaId);
    }

    @Override
    public List<Libro> findByAnioPublicacion(int anio) {
        return libroRepository.findByAnioPublicacion(anio);
    }

    @Override
    public List<Libro> findByAutorOrdenado(String autor) {
        return libroRepository.findByAutorOrdenado(autor);
    }

    @Override
    public List<Libro> findAllOrdenadosPorTitulo() {
        return libroRepository.findAllOrdenadosPorTitulo();
    }
}