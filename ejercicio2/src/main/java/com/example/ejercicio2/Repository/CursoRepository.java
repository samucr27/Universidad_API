package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    Optional<Curso> findByNombre(String nombre);

    List<Curso> findByNombreContainingIgnoreCase(String nombre);

    List<Curso> findByCreditos(int creditos);

    boolean existsByNombre(String nombre);

    // Consulta nativa que usa la tabla intermedia estudiante_curso
    // generada por la relación ManyToMany para buscar cursos de un estudiante.
    @Query(value = "SELECT * FROM cursos WHERE id IN " +
            "(SELECT curso_id FROM estudiante_curso WHERE estudiante_id = :estudianteId)",
            nativeQuery = true)
    List<Curso> findCursosByEstudianteId(@Param("estudianteId") Long estudianteId);

    @Query(value = "SELECT * FROM cursos ORDER BY creditos DESC",
            nativeQuery = true)
    List<Curso> findAllOrdenadosPorCreditos();
}