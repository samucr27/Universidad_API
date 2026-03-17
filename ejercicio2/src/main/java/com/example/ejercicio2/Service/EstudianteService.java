package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Estudiante;
import java.util.List;

public interface EstudianteService {

    List<Estudiante> findAll();
    Estudiante findById(Long id);
    Estudiante save(Estudiante estudiante);
    Estudiante update(Long id, Estudiante estudiante);
    void deleteById(Long id);
    Estudiante inscribirCurso(Long estudianteId, Long cursoId);
    Estudiante desinscribirCurso(Long estudianteId, Long cursoId);
    List<Estudiante> findByNombreContaining(String nombre);
    List<Estudiante> findEstudiantesByCursoId(Long cursoId);
    List<Estudiante> findAllOrdenadosPorNombre();
}