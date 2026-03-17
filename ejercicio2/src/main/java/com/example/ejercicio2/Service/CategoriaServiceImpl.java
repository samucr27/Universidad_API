package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Categoria;
import com.example.ejercicio2.Repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service: marca esta clase como componente de lógica de negocio.
// Spring la detecta automáticamente y la registra como bean.
// Al implementar CategoriaService, Spring sabe qué inyectar cuando el Controller pide un CategoriaServiceImpl.
@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    @Override
    public Categoria save(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new RuntimeException("Ya existe una categoría con el nombre: " + categoria.getNombre());
        }
        return categoriaRepository.save(categoria);
    }

    @Override
    public Categoria update(Long id, Categoria categoriaActualizada) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + id));
        categoria.setNombre(categoriaActualizada.getNombre());
        categoria.setDescripcion(categoriaActualizada.getDescripcion());
        return categoriaRepository.save(categoria);
    }

    @Override
    public void deleteById(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoría no encontrada con id: " + id);
        }
        categoriaRepository.deleteById(id);
    }

    @Override
    public List<Categoria> findByNombreContaining(String nombre) {
        return categoriaRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Categoria> findCategoriasConLibros() {
        return categoriaRepository.findCategoriasConLibros();
    }

    @Override
    public List<Categoria> findAllOrdenadosPorNombre() {
        return categoriaRepository.findAllOrdenadosPorNombre();
    }
}