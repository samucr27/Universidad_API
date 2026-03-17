package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Usuario;
import java.util.List;

public interface UsuarioService {

    List<Usuario> findAll();
    Usuario findById(Long id);
    Usuario save(Usuario usuario);
    Usuario update(Long id, Usuario usuario);
    void deleteById(Long id);
    Usuario findByCorreo(String correo);
    List<Usuario> findByNombreContaining(String nombre);
    List<Usuario> findUsuariosSinPerfil();
    List<Usuario> findAllOrdenadosPorNombre();
}