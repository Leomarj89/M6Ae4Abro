package com.example.M6Ae4Abro.security;

import com.example.M6Ae4Abro.model.Usuario;
import com.example.M6Ae4Abro.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario u = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Mapear "ADMIN" -> "ROLE_ADMIN", "USER" -> "ROLE_USER"
        List<SimpleGrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole()));

        return User.builder()
                .username(u.getUsername())
                .password(u.getPassword()) // hash BCrypt desde BD
                .authorities(authorities)
                .accountLocked(false)
                .disabled(false)
                .build();
    }
}