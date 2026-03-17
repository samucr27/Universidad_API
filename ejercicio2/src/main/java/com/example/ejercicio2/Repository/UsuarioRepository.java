package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByCorreo(String correo);

    List<Usuario> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByCorreo(String correo);

    @Query(value = "SELECT * FROM usuarios WHERE id NOT IN (SELECT usuario_id FROM perfiles_usuario)",
            nativeQuery = true)
    List<Usuario> findUsuariosSinPerfil();

    @Query(value = "SELECT * FROM usuarios ORDER BY nombre ASC",
            nativeQuery = true)
    List<Usuario> findAllOrdenadosPorNombre();
}