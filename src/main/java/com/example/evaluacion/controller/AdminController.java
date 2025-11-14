package com.example.evaluacion.controller;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.service.IServicioService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private IServicioService servicioService;

	@Autowired
	private IProfesionalService profesionalService;

	@Autowired
	private IUsuarioService usuarioService;

	// Mostrar panel admin
	@GetMapping
	public String panelAdmin(Model model) {
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("profesionales", profesionalService.listar());
		model.addAttribute("servicio", new Servicio());
		model.addAttribute("profesional", new Profesional());

		// Agregar la lista de usuarios para el select
		List<Usuario> usuarios = usuarioService.listar();
		model.addAttribute("usuarios", usuarios);

		return "admin";
	}

	// ==================== SERVICIOS ====================
	@PostMapping("/servicio/guardar")
	public String guardarServicio(@ModelAttribute Servicio servicio) {
		servicioService.guardar(servicio);
		return "redirect:/admin";
	}

	@GetMapping("/servicio/editar/{id}")
	public String editarServicio(@PathVariable Integer id, Model model) {
		model.addAttribute("servicio", servicioService.obtenerPorId(id));
		model.addAttribute("profesional", new Profesional());
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("profesionales", profesionalService.listar());

		// Agregar usuarios también aquí
		List<Usuario> usuarios = usuarioService.listar();
		model.addAttribute("usuarios", usuarios);

		return "admin";
	}

	@GetMapping("/servicio/eliminar/{id}")
	public String eliminarServicio(@PathVariable Integer id) {
		servicioService.eliminar(id);
		return "redirect:/admin";
	}

	// ==================== PROFESIONALES ====================
	@PostMapping("/profesional/guardar")
	public String guardarProfesional(@RequestParam(value = "idProfesional", required = false) Integer idProfesional,
			@RequestParam("especialidad") String especialidad,
			@RequestParam(value = "horariodisponible", required = false) String horario,
			@RequestParam("usuarioId") Integer usuarioId) {

		Profesional profesional = (idProfesional != null && idProfesional > 0)
				? profesionalService.obtenerPorId(idProfesional)
				: new Profesional();

		profesional.setEspecialidad(especialidad);
		if (horario != null && !horario.isBlank()) {
			profesional.setHorariodisponible(java.time.LocalDateTime.parse(horario));
		} else {
			profesional.setHorariodisponible((java.time.LocalDateTime) null);
		}
		profesional.setUsuario(usuarioService.obtenerPorId(usuarioId));

		profesionalService.guardar(profesional);
		return "redirect:/admin";
	}

	@GetMapping("/profesional/editar/{id}")
	public String editarProfesional(@PathVariable Integer id, Model model) {

		model.addAttribute("profesional", profesionalService.obtenerPorId(id));
		model.addAttribute("profesionales", profesionalService.listar());
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("usuarios", usuarioService.listar());
		model.addAttribute("servicio", new Servicio());

		return "admin";
	}

	@GetMapping("/profesional/eliminar/{id}")
	public String eliminarProfesional(@PathVariable Integer id) {
		profesionalService.eliminar(id);
		return "redirect:/admin";
	}
}