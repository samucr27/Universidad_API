package com.example.ejercicio2.Repository;

import com.example.ejercicio2.Model.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuario, Long> {

    Optional<PerfilUsuario> findByDocumento(String documento);

    // Derived Query sobre la FK de la relación OneToOne con Usuario.
    Optional<PerfilUsuario> findByUsuarioId(Long usuarioId);

    boolean existsByDocumento(String documento);

    // Verifica si un usuario ya tiene perfil asignado (relación OneToOne).
    boolean existsByUsuarioId(Long usuarioId);

    @Query(value = "SELECT * FROM perfiles_usuario WHERE telefono = :telefono",
            nativeQuery = true)
    List<PerfilUsuario> findByTelefono(@Param("telefono") String telefono);

    @Query(value = "SELECT * FROM perfiles_usuario ORDER BY documento ASC",
            nativeQuery = true)
    List<PerfilUsuario> findAllOrdenadosPorDocumento();
}