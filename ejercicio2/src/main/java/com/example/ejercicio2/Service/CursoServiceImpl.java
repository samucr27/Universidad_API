package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Curso;
import com.example.ejercicio2.Repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    public List<Curso> findAll() { return cursoRepository.findAll(); }

    @Override
    public Curso findById(Long id) { return cursoRepository.findById(id).orElse(null); }

    @Override
    public Curso save(Curso curso) {
        if (cursoRepository.existsByNombre(curso.getNombre())) {
            throw new RuntimeException("Ya existe un curso con el nombre: " + curso.getNombre());
        }
        return cursoRepository.save(curso);
    }

    @Override
    public Curso update(Long id, Curso cursoActualizado) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + id));
        curso.setNombre(cursoActualizado.getNombre());
        curso.setCreditos(cursoActualizado.getCreditos());
        return cursoRepository.save(curso);
    }

    @Override
    public void deleteById(Long id) {
        if (!cursoRepository.existsById(id)) {
            throw new RuntimeException("Curso no encontrado con id: " + id);
        }
        cursoRepository.deleteById(id);
    }

    @Override
    public List<Curso> findByNombreContaining(String nombre) { return cursoRepository.findByNombreContainingIgnoreCase(nombre); }

    @Override
    public List<Curso> findByCreditos(int creditos) { return cursoRepository.findByCreditos(creditos); }

    @Override
    public List<Curso> findCursosByEstudianteId(Long estudianteId) { return cursoRepository.findCursosByEstudianteId(estudianteId); }

    @Override
    public List<Curso> findAllOrdenadosPorCreditos() { return cursoRepository.findAllOrdenadosPorCreditos(); }
}