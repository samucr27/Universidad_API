package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.Usuario;
import com.example.ejercicio2.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Usuario> findAll() { return usuarioRepository.findAll(); }

    @Override
    public Usuario findById(Long id) { return usuarioRepository.findById(id).orElse(null); }

    @Override
    public Usuario save(Usuario usuario) {
        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            throw new RuntimeException("Ya existe un usuario con el correo: " + usuario.getCorreo());
        }
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario update(Long id, Usuario usuarioActualizado) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        usuario.setNombre(usuarioActualizado.getNombre());
        usuario.setCorreo(usuarioActualizado.getCorreo());
        return usuarioRepository.save(usuario);
    }

    @Override
    public void deleteById(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario findByCorreo(String correo) { return usuarioRepository.findByCorreo(correo).orElse(null); }

    @Override
    public List<Usuario> findByNombreContaining(String nombre) { return usuarioRepository.findByNombreContainingIgnoreCase(nombre); }

    @Override
    public List<Usuario> findUsuariosSinPerfil() { return usuarioRepository.findUsuariosSinPerfil(); }

    @Override
    public List<Usuario> findAllOrdenadosPorNombre() { return usuarioRepository.findAllOrdenadosPorNombre(); }
}