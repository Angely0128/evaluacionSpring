package com.example.evaluacion.security;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
        Integer id = user.getId();
        String email = user.getUsername() != null ? user.getUsername() : "";

        // Admin fijo: ID 1
        if (id != null && id == 1) {
            response.sendRedirect("/admin");
            return;
        }

        // Profesionales: emails @profesional.com
        if (email.toLowerCase().endsWith("@profesional.com")) {
            response.sendRedirect("/profesional/panel");
            return;
        }

        // Resto: pacientes
        response.sendRedirect("/usuario/citas");
    }
}
