package com.example.evaluacion.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.service.IServicioService;

@Controller
public class IndexController {
	@Autowired
	private IServicioService servicioService;

	@GetMapping({ "/", "/index" })
	public String mostrarInicio(Model model) {
		// Este método lista todos los servicios desde la BD
		List<Servicio> listaServicios = servicioService.listar();
		model.addAttribute("servicios", listaServicios);
		return "index";
	}

}
