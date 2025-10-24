package com.example.evaluacion.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.evaluacion.model.Usuario;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

	@GetMapping("/acceso")
	public String mostrarLogin() {
		return "acceso"; // nombre del HTML sin .html
	}

	@PostMapping("/login")
	public String procesarLogin(@RequestParam String correo, @RequestParam String clave, Model model) {
		// Aquí puedes validar usuario y contraseña (más adelante lo conectamos al
		// servicio)
		// Si el login es correcto:
		return "redirect:/citas/agendar"; // redirige al panel de citas
	}

	@GetMapping("/registro")
	public String mostrarRegistro(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "registro"; // tu página de registro
	}
}