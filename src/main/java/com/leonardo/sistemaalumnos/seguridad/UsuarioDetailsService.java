/* Esta clase:
Busca un Usuario por su email.
Devuelve un UserDetails (clase de Spring).
Es marcada con @Service, lo que la registra como un bean automáticamente.
*/

package com.leonardo.sistemaalumnos.seguridad;

import com.leonardo.sistemaalumnos.model.Usuario;
import com.leonardo.sistemaalumnos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String nombreUsuario) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByNombreUsuario(nombreUsuario)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return new CustomUserDetails(usuario); // ✅ Devuelvo mi clase personalizada
    }
}
