package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Curso;
import com.example.ejercicio2.Model.Estudiante;
import com.example.ejercicio2.Repository.CursoRepository;
import com.example.ejercicio2.Repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;

    // Estudiante tiene relación ManyToMany con Curso, por eso se inyecta
    // también el CursoRepository para validar que el curso exista
    // al inscribir o desinscribir al estudiante.
    public EstudianteServiceImpl(EstudianteRepository estudianteRepository,
                                 CursoRepository cursoRepository) {
        this.estudianteRepository = estudianteRepository;
        this.cursoRepository = cursoRepository;
    }

    @Override
    public List<Estudiante> findAll() { return estudianteRepository.findAll(); }

    @Override
    public Estudiante findById(Long id) { return estudianteRepository.findById(id).orElse(null); }

    @Override
    public Estudiante save(Estudiante estudiante) {
        if (estudianteRepository.existsByCorreo(estudiante.getCorreo())) {
            throw new RuntimeException("Ya existe un estudiante con el correo: " + estudiante.getCorreo());
        }
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante update(Long id, Estudiante estudianteActualizado) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));
        estudiante.setNombre(estudianteActualizado.getNombre());
        estudiante.setCorreo(estudianteActualizado.getCorreo());
        return estudianteRepository.save(estudiante);
    }

    @Override
    public void deleteById(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con id: " + id);
        }
        estudianteRepository.deleteById(id);
    }

    @Override
    public Estudiante inscribirCurso(Long estudianteId, Long cursoId) {
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + estudianteId));
        // Agrega el curso al Set del estudiante (relación ManyToMany).
        // JPA inserta automáticamente en la tabla intermedia estudiante_curso.
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + cursoId));
        estudiante.getCursos().add(curso);
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante desinscribirCurso(Long estudianteId, Long cursoId) {
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + estudianteId));
        // Elimina el curso del Set del estudiante (relación ManyToMany).
        // JPA elimina automáticamente el registro en la tabla intermedia estudiante_curso.
        estudiante.getCursos().removeIf(c -> c.getId().equals(cursoId));
        return estudianteRepository.save(estudiante);
    }

    @Override
    public List<Estudiante> findByNombreContaining(String nombre) { return estudianteRepository.findByNombreContainingIgnoreCase(nombre); }

    @Override
    public List<Estudiante> findEstudiantesByCursoId(Long cursoId) { return estudianteRepository.findEstudiantesByCursoId(cursoId); }

    @Override
    public List<Estudiante> findAllOrdenadosPorNombre() { return estudianteRepository.findAllOrdenadosPorNombre(); }
}