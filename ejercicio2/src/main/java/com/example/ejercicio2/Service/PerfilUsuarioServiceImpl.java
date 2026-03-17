package com.example.ejercicio2.Service;

import com.example.ejercicio2.Model.PerfilUsuario;
import com.example.ejercicio2.Model.Usuario;
import com.example.ejercicio2.Repository.PerfilUsuarioRepository;
import com.example.ejercicio2.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PerfilUsuarioServiceImpl implements PerfilUsuarioService {

    private final PerfilUsuarioRepository perfilUsuarioRepository;
    private final UsuarioRepository usuarioRepository;

    public PerfilUsuarioServiceImpl(PerfilUsuarioRepository perfilUsuarioRepository,
                                    UsuarioRepository usuarioRepository) {
        this.perfilUsuarioRepository = perfilUsuarioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<PerfilUsuario> findAll() {
        return perfilUsuarioRepository.findAll();
    }

    @Override
    public PerfilUsuario findById(Long id) {
        return perfilUsuarioRepository.findById(id).orElse(null);
    }

    @Override
    public PerfilUsuario save(PerfilUsuario perfil) {
        if (perfilUsuarioRepository.existsByDocumento(perfil.getDocumento())) {
            throw new RuntimeException("Ya existe un perfil con el documento: " + perfil.getDocumento());
        }
        if (perfil.getUsuario() == null || perfil.getUsuario().getId() == 0) {
            throw new RuntimeException("El perfil debe tener un usuario asignado");
        }
        Long usuarioId = perfil.getUsuario().getId();
        if (perfilUsuarioRepository.existsByUsuarioId(usuarioId)) {
            throw new RuntimeException("El usuario ya tiene un perfil asignado");
        }
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioId));
        perfil.setUsuario(usuario);
        return perfilUsuarioRepository.save(perfil);
    }

    @Override
    public PerfilUsuario update(Long id, PerfilUsuario perfilActualizado) {
        PerfilUsuario perfil = perfilUsuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con id: " + id));
        perfil.setDocumento(perfilActualizado.getDocumento());
        perfil.setTelefono(perfilActualizado.getTelefono());
        return perfilUsuarioRepository.save(perfil);
    }

    @Override
    // @Transactional: asegura que toda la operación se ejecute en una sola transacción.
    // Si algo falla, hace rollback automáticamente.
    @Transactional
    public void deleteById(Long id) {
        if (!perfilUsuarioRepository.existsById(id)) {
            throw new RuntimeException("Perfil no encontrado con id: " + id);
        }
        // Busca el perfil y desasocia del usuario en la tabla usuarios
        // antes de eliminar para no violar la integridad referencial (OneToOne)
        PerfilUsuario perfil = perfilUsuarioRepository.findById(id).get();
        Usuario usuario = perfil.getUsuario();
        usuario.setPerfil(null);
        usuarioRepository.save(usuario);
        perfilUsuarioRepository.deleteById(id);
    }

    @Override
    public PerfilUsuario findByUsuarioId(Long usuarioId) {
        return perfilUsuarioRepository.findByUsuarioId(usuarioId).orElse(null);
    }

    @Override
    public PerfilUsuario findByDocumento(String documento) {
        return perfilUsuarioRepository.findByDocumento(documento).orElse(null);
    }
}