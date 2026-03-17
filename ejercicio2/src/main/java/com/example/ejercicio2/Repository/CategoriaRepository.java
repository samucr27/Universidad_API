package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// @Repository: marca esta interfaz como componente de acceso a datos (DAO).
// Spring la detecta automáticamente y la registra como bean.
// Al extender JpaRepository, hereda métodos CRUD básicos como save, findById, findAll, deleteById.
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    // Derived Query: Spring genera el SQL automáticamente a partir del nombre del metodo.
    // Genera: SELECT * FROM categorias WHERE nombre = ?
    Optional<Categoria> findByNombre(String nombre);

    // Genera: SELECT * FROM categorias WHERE LOWER(nombre) LIKE LOWER('%?%')
    List<Categoria> findByNombreContainingIgnoreCase(String nombre);

    // Genera: SELECT COUNT(*) > 0 FROM categorias WHERE nombre = ?
    boolean existsByNombre(String nombre);

    // @Query: permite escribir una consulta SQL nativa personalizada.
    // nativeQuery = true: indica que es SQL puro de PostgreSQL, no JPQL.
    @Query(value = "SELECT * FROM categorias WHERE id IN (SELECT categoria_id FROM libros)",
            nativeQuery = true)
    List<Categoria> findCategoriasConLibros();

    @Query(value = "SELECT * FROM categorias ORDER BY nombre ASC",
            nativeQuery = true)
    List<Categoria> findAllOrdenadosPorNombre();
}