package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCorreo(String correo);

    List<Estudiante> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByCorreo(String correo);

    // Consulta nativa que usa la tabla intermedia estudiante_curso
    // generada por la relación ManyToMany para buscar estudiantes de un curso.
    @Query(value = "SELECT * FROM estudiantes WHERE id IN " +
            "(SELECT estudiante_id FROM estudiante_curso WHERE curso_id = :cursoId)",
            nativeQuery = true)
    List<Estudiante> findEstudiantesByCursoId(@Param("cursoId") Long cursoId);

    @Query(value = "SELECT * FROM estudiantes ORDER BY nombre ASC",
            nativeQuery = true)
    List<Estudiante> findAllOrdenadosPorNombre();
}