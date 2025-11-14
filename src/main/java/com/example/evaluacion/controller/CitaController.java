package com.example.evaluacion.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.service.ICitaService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IServicioService;
import com.example.evaluacion.service.IUsuarioService;

@Controller
@RequestMapping("/usuario")
public class CitaController {

    @Autowired
    private ICitaService citaService;
    @Autowired
    private IServicioService servicioService;
    @Autowired
    private IUsuarioService usuarioService;
    @Autowired
    private IProfesionalService profesionalService;

    // Mostrar panel del usuario (con citas y formulario de agendamiento)
    @GetMapping("/citas")
    public String verCitas(Model model, Principal principal) {
        // Obtener el usuario logueado
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName());

        // Listar servicios y citas del usuario
        model.addAttribute("servicios", servicioService.listar());
        model.addAttribute("citas", citaService.listarPorUsuario(usuario));
        model.addAttribute("nuevaCita", new Cita());
        model.addAttribute("usuario", usuario);

        return "cita"; // plantilla existente en templates/
    }

    // Agendar nueva cita
    @PostMapping("/citas/agendar")
    public String agendarCita(@ModelAttribute("nuevaCita") Cita cita, Principal principal) {
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName());
        cita.setUsuario(usuario);

        // Asignar profesional por defecto (usuario ID 2)
        Usuario usuarioProfesional = usuarioService.buscarPorId(2);
        Profesional profesional = profesionalService.buscarPorUsuarioId(usuarioProfesional);
        cita.setProfesional(profesional);

        if (cita.getEstado() == null || cita.getEstado().isBlank()) {
            cita.setEstado("PROGRAMADA");
        }
        citaService.save(cita);
        return "redirect:/usuario/citas";
    }

    // Cancelar una cita
    @GetMapping("/citas/cancelar/{id}")
    public String cancelarCita(@PathVariable Integer id, @RequestParam(name = "motivo", required = false) String motivo) {
        citaService.findById(id).ifPresent(c -> {
            c.setEstado("CANCELADA_PACIENTE");
            c.setMotivoCancelacion(motivo);
            citaService.save(c);
        });
        return "redirect:/usuario/citas";
    }

    // Editar (reprogramar) una cita
    @PostMapping("/citas/editar")
    public String editarCita(@ModelAttribute("cita") Cita cita) {
        citaService.findById(cita.getId()).ifPresent(c -> {
            // Solo actualizamos la fecha/hora y mantenemos el resto de datos
            c.setFechaHora(cita.getFechaHora());
            c.setEstado("REPROGRAMADA");
            citaService.save(c);
        });
        return "redirect:/usuario/citas";
    }
}