package com.example.evaluacion.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.service.ICitaService;
import com.example.evaluacion.service.IProfesionalService;
import com.example.evaluacion.service.IServicioService;
import com.example.evaluacion.service.IUsuarioService;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private IServicioService servicioService;

    @Autowired
    private IProfesionalService profesionalService;

    @Autowired
    private ICitaService citaService;

    @Autowired
    private IUsuarioService usuarioService;

    // ================== SERVICIOS ==================

    @GetMapping("/servicios")
    public List<Servicio> listarServicios() {
        return servicioService.listar();
    }

    @GetMapping("/servicios/{id}")
    public ResponseEntity<Servicio> obtenerServicio(@PathVariable Integer id) {
        Servicio servicio = servicioService.obtenerPorId(id);
        if (servicio == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(servicio);
    }

    @PostMapping("/servicios")
    public ResponseEntity<Servicio> crearServicio(@RequestBody Servicio servicio) {
        servicioService.guardar(servicio);
        return new ResponseEntity<>(servicio, HttpStatus.CREATED);
    }

    @PutMapping("/servicios/{id}")
    public ResponseEntity<Servicio> actualizarServicio(@PathVariable Integer id, @RequestBody Servicio servicio) {
        Servicio existente = servicioService.obtenerPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        servicio.setId(id);
        servicioService.guardar(servicio);
        return ResponseEntity.ok(servicio);
    }

    @DeleteMapping("/servicios/{id}")
    public ResponseEntity<Void> eliminarServicio(@PathVariable Integer id) {
        Servicio existente = servicioService.obtenerPorId(id);
        if (existente == null) {
            return ResponseEntity.notFound().build();
        }
        servicioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ================== PROFESIONALES ==================

    @GetMapping("/profesionales")
    public List<Profesional> listarProfesionales() {
        return profesionalService.listar();
    }

    @GetMapping("/profesionales/{id}")
    public ResponseEntity<Profesional> obtenerProfesional(@PathVariable Integer id) {
        Profesional profesional = profesionalService.obtenerPorId(id);
        if (profesional == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(profesional);
    }

    // ================== USUARIOS ==================

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return usuarioService.listar();
    }

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerUsuario(@PathVariable Integer id) {
        Usuario usuario = usuarioService.buscarPorId(id);
        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuario);
    }

    // ================== CITAS ==================

    @GetMapping("/citas")
    public List<Cita> listarCitas() {
        return citaService.Citas();
    }

    @GetMapping("/citas/{id}")
    public ResponseEntity<Cita> obtenerCita(@PathVariable Integer id) {
        return citaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/citas/usuario/{usuarioId}")
    public List<Cita> listarCitasPorUsuario(@PathVariable Integer usuarioId) {
        return citaService.findByUsuario(usuarioId);
    }

    @GetMapping("/citas/profesional/{profesionalId}")
    public List<Cita> listarCitasPorProfesional(@PathVariable Integer profesionalId) {
        return citaService.findByProfesional(profesionalId);
    }

    @PostMapping("/citas")
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita) {
        Cita guardada = citaService.save(cita);
        return new ResponseEntity<>(guardada, HttpStatus.CREATED);
    }

    @PutMapping("/citas/{id}")
    public ResponseEntity<Cita> actualizarCita(@PathVariable Integer id, @RequestBody Cita cita) {
        if (citaService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        cita.setId(id);
        Cita guardada = citaService.save(cita);
        return ResponseEntity.ok(guardada);
    }

    @DeleteMapping("/citas/{id}")
    public ResponseEntity<Void> eliminarCita(@PathVariable Integer id) {
        if (citaService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
