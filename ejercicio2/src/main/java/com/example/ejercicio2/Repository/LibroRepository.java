package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByAutor(String autor);

    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    // Derived Query sobre la FK: Spring entiende que categoriaId
    // hace referencia al id del objeto Categoria dentro de Libro.
    List<Libro> findByCategoriaId(Long categoriaId);

    List<Libro> findByAnioPublicacion(int anio);

    // @Param: vincula el parámetro del metodo con el :autor dentro del SQL.
    @Query(value = "SELECT * FROM libros WHERE autor = :autor ORDER BY anio_publicacion ASC",
            nativeQuery = true)
    List<Libro> findByAutorOrdenado(@Param("autor") String autor);

    @Query(value = "SELECT * FROM libros ORDER BY titulo ASC",
            nativeQuery = true)
    List<Libro> findAllOrdenadosPorTitulo();
}