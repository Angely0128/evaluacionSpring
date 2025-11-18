package com.example.evaluacion.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.evaluacion.model.Usuario;

public class CustomUserDetails implements UserDetails {
    private final Usuario usuario;

    public CustomUserDetails(Usuario usuario) {
        this.usuario = usuario;
    }

    public Integer getId() {
        return usuario.getId();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // ADMIN fijo por ID 1
        if (usuario.getId() != null && usuario.getId() == 1) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
        }

        // Profesionales: cualquier usuario con email @profesional.com
        String email = usuario.getEmail() != null ? usuario.getEmail() : "";
        if (email.toLowerCase().endsWith("@profesional.com")) {
            return List.of(new SimpleGrantedAuthority("ROLE_PROF"));
        }

        // Resto: pacientes
        return List.of(new SimpleGrantedAuthority("ROLE_PACIENTE"));
    }

    @Override
    public String getPassword() {
        return usuario.getPassword();
    }

    @Override
    public String getUsername() {
        return usuario.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
