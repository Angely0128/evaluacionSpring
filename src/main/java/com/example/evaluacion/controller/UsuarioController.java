package com.example.evaluacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.service.ICitaService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IServicioService;
import com.example.evaluacion.service.IUsuarioService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private IUsuarioService usuarioService;

	@Autowired
	private IServicioService servicioService;

	@Autowired
	private IProfesionalService profesionalService;

	@Autowired
	private ICitaService citaService;

	@GetMapping
	public String login() {
		return "usuario";
	}

	@PostMapping("/registrar")
	public String registrarUsuario(@ModelAttribute Usuario usuario, Model model) {
		usuarioService.registrarUsuario(usuario);
		model.addAttribute("mensaje", "Registro exitoso, ahora puedes iniciar sesión.");
		return "usuario";
	}

	@GetMapping("/panel")
	public String panelUsuario(Model model) {
		return "redirect:/usuario/citas";
	}
}
