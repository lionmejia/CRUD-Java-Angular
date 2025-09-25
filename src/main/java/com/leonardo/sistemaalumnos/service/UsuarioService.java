package com.leonardo.sistemaalumnos.service;

import com.leonardo.sistemaalumnos.model.Usuario;
import com.leonardo.sistemaalumnos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;  // 💡 Agregado

    // Guardar un nuevo usuario
    public Usuario guardarUsuario(Usuario usuario) {
        // 💡 Encriptamos antes de guardar
        String passwordEncriptada = passwordEncoder.encode(usuario.getContrasenia());
        usuario.setContrasenia(passwordEncriptada);
        return usuarioRepository.save(usuario);
    }

    // Buscar usuario por nombre de usuario (para login)
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
        return usuarioRepository.findByNombreUsuario(nombreUsuario);
    }

    // Obtener todos los usuarios (opcional)
    public Iterable<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}
