package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Categoria;
import java.util.List;

// Interfaz que define el contrato del servicio de Categoria.
// Esto permite cambiar la implementación sin modificar el Controller.
public interface CategoriaService {

    List<Categoria> findAll();
    Categoria findById(Long id);
    Categoria save(Categoria categoria);
    Categoria update(Long id, Categoria categoria);
    void deleteById(Long id);
    List<Categoria> findByNombreContaining(String nombre);
    List<Categoria> findCategoriasConLibros();
    List<Categoria> findAllOrdenadosPorNombre();
}