package com.example.ejercicio2.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String nombre;

    @Column(nullable = false, unique = true, length = 120)
    private String correo;

    // @ManyToMany: relación muchos a muchos — un estudiante puede tener muchos cursos
    // y un curso puede tener muchos estudiantes.
    @ManyToMany

    // @JoinTable: define la tabla intermedia que gestiona la relación ManyToMany.
    // joinColumns: FK que apunta al estudiante en la tabla intermedia.
    // inverseJoinColumns: FK que apunta al curso en la tabla intermedia.
    @JoinTable(
            name = "estudiante_curso",
            joinColumns = @JoinColumn(name = "estudiante_id"),
            inverseJoinColumns = @JoinColumn(name = "curso_id")
    )
    @JsonIgnoreProperties("estudiantes")
    private Set<Curso> cursos = new HashSet<>();

    public Estudiante() {}

    public Estudiante(Long id, String nombre, String correo, Set<Curso> cursos) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.cursos = cursos;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public Set<Curso> getCursos() { return cursos; }
    public void setCursos(Set<Curso> cursos) { this.cursos = cursos; }

    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', correo='" + correo + "'}";
    }
}