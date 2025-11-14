package com.example.evaluacion.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.service.ICitaService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IUsuarioService;

@Controller
public class ProfesionalController {

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IProfesionalService profesionalService;

    @Autowired
    private ICitaService citaService;

    @GetMapping("/profesional/panel")
    public String panelProfesional(Model model, Principal principal) {
        // Usuario autenticado
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName());

        // Profesional asociado a este usuario (si existe)
        Profesional profesional = profesionalService.buscarPorUsuarioId(usuario);

        model.addAttribute("profesional", profesional);

        if (profesional != null && profesional.getIdProfesional() != null) {
            model.addAttribute("citas", citaService.listarPorProfesional(profesional.getIdProfesional()));
        } else {
            model.addAttribute("citas", java.util.List.of());
        }

        return "profesional"; // profesional.html
    }
}
