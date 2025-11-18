package com.example.evaluacion.controller;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.model.Cita;
import com.example.evaluacion.service.ICitaService;
import com.example.evaluacion.service.IServicioService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IUsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

	@Autowired
	private ICitaService citaService;

	// Mostrar panel admin
	@GetMapping
	public String panelAdmin(Model model) {
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("profesionales", profesionalService.listar());
		model.addAttribute("servicio", new Servicio());
		model.addAttribute("profesional", new Profesional());
		model.addAttribute("citas", citaService.Citas());

		// Agregar la lista de usuarios para el select (solo correos @profesional.com)
		List<Usuario> usuarios = obtenerUsuariosProfesionales();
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

		// Agregar usuarios también aquí (solo correos @profesional.com)
		List<Usuario> usuarios = obtenerUsuariosProfesionales();
		model.addAttribute("usuarios", usuarios);

		return "admin";
	}

	@GetMapping("/servicio/eliminar/{id}")
	public String eliminarServicio(@PathVariable Integer id) {
		servicioService.eliminar(id);
		return "redirect:/admin";
	}

	// ==================== PROFESIONALES ====================
	@GetMapping("/profesional/nuevo")
	public String nuevoProfesional(Model model) {
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("profesionales", profesionalService.listar());
		model.addAttribute("servicio", new Servicio());
		model.addAttribute("profesional", new Profesional());
		model.addAttribute("citas", citaService.Citas());
		List<Usuario> usuarios = obtenerUsuariosProfesionales();
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("nuevoUsuario", new Usuario());
		model.addAttribute("mostrarFormularioNuevoProfesional", true);

		return "admin";
	}

	@PostMapping("/profesional/crear")
	public String crearProfesional(@ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
			@RequestParam("especialidad") String especialidad,
			@RequestParam(value = "horariodisponible", required = false) String horario,
			RedirectAttributes redirectAttributes) {

		// Registrar usuario (se encargará de fecha_registro y validaciones de email duplicado)
		Usuario usuarioCreado = usuarioService.registrarUsuario(nuevoUsuario);

		// Crear profesional asociado a ese usuario
		Profesional profesional = new Profesional();
		profesional.setEspecialidad(especialidad);
		if (horario != null && !horario.isBlank()) {
			profesional.setHorariodisponible(java.time.LocalDateTime.parse(horario));
		} else {
			profesional.setHorariodisponible((java.time.LocalDateTime) null);
		}
		profesional.setUsuario(usuarioCreado);
		profesionalService.guardar(profesional);

		redirectAttributes.addFlashAttribute("mensajeProfesional", "Profesional registrado correctamente desde el administrador.");
		return "redirect:/admin";
	}

	@PostMapping("/profesional/guardar")
	public String guardarProfesional(@RequestParam(value = "idProfesional", required = false) Integer idProfesional,
			@RequestParam("especialidad") String especialidad,
			@RequestParam(value = "horariodisponible", required = false) String horario,
			@RequestParam("usuarioId") Integer usuarioId,
			RedirectAttributes redirectAttributes) {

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
		redirectAttributes.addFlashAttribute("mensajeProfesional", "Profesional guardado correctamente.");
		return "redirect:/admin";
	}

	@GetMapping("/profesional/editar/{id}")
	public String editarProfesional(@PathVariable Integer id, Model model) {

		model.addAttribute("profesional", profesionalService.obtenerPorId(id));
		model.addAttribute("profesionales", profesionalService.listar());
		model.addAttribute("servicios", servicioService.listar());
		model.addAttribute("usuarios", obtenerUsuariosProfesionales());
		model.addAttribute("servicio", new Servicio());

		return "admin";
	}

	@GetMapping("/profesional/eliminar/{id}")
	public String eliminarProfesional(@PathVariable Integer id) {
		profesionalService.eliminar(id);
		return "redirect:/admin";
	}

	private List<Usuario> obtenerUsuariosProfesionales() {
		List<Usuario> usuarios = usuarioService.listar();
		usuarios.removeIf(u -> u.getEmail() == null || !u.getEmail().toLowerCase().endsWith("@profesional.com"));
		return usuarios;
	}

	// ==================== CITAS (ADMIN) ====================
	@PostMapping("/cita/asignar-profesional")
	public String asignarProfesionalACita(@RequestParam("citaId") Integer citaId,
			@RequestParam("profesionalId") Integer profesionalId,
			RedirectAttributes redirectAttributes) {
		var citaOpt = citaService.findById(citaId);
		if (citaOpt.isPresent()) {
			var cita = citaOpt.get();
			var profesional = profesionalService.obtenerPorId(profesionalId);
			cita.setProfesional(profesional);
			citaService.save(cita);
			redirectAttributes.addFlashAttribute("mensajeCita", "Profesional asignado correctamente a la cita.");
		}
		return "redirect:/admin";
	}
}