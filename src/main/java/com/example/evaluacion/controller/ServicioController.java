package com.example.evaluacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.repository.IServicioRepository;

@Controller
@RequestMapping("/admin/servicios")
public class ServicioController {

	@Autowired
	private IServicioRepository servicioRepository;

	@GetMapping
	public String listarServicios(Model model) {
		model.addAttribute("servicios", servicioRepository.findAll());
		model.addAttribute("servicio", new Servicio());
		return "redirect:/admin";
	}

	@PostMapping("/guardar")
	public String guardar(@ModelAttribute Servicio servicio) {
		servicioRepository.save(servicio);
		return "redirect:/admin";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Integer id) {
		servicioRepository.deleteById(id);
		return "redirect:/admin";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable Integer id, Model model) {
		model.addAttribute("servicio", servicioRepository.findById(id).orElse(new Servicio()));
		model.addAttribute("servicios", servicioRepository.findAll());
		return "admin";
	}
}
