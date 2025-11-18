package com.example.evaluacion.service;

import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.repository.IProfesionalRepository;
import com.example.evaluacion.repository.IUsuarioRepository;
import com.example.evaluacion.repository.ICitaRepository;
import com.example.evaluacion.model.Cita;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProfesionalServiceImplement implements IProfesionalService {

	@Autowired
	private IProfesionalRepository profesionalRepository;

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@Autowired
	private ICitaRepository citaRepository;

	@Override
	public List<Profesional> listar() {
		return profesionalRepository.findAll();
	}

	@Override
	public void guardar(Profesional profesional) {
		profesionalRepository.save(profesional);
	}

	@Override
	public Profesional obtenerPorId(Integer id) {
		return profesionalRepository.findById(id).orElse(null);
	}

	@Override
	@Transactional
	public void eliminar(Integer id) {
		Profesional prof = profesionalRepository.findById(id).orElse(null);
		if (prof != null) {
			// 1) Eliminar citas asociadas a este profesional
			List<Cita> citas = citaRepository.findByProfesional_Id(id);
			if (citas != null && !citas.isEmpty()) {
				citaRepository.deleteAll(citas);
			}
			// 2) Romper la relación con Usuario (solo desde el lado del profesional)
			prof.setUsuario(null);
			profesionalRepository.save(prof);
			// 3) Eliminar el profesional
			profesionalRepository.deleteById(id);
		}
	}

	// Implementación correcta: busca el profesional por ID del usuario
	@Override
	public Profesional buscarPorUsuarioId(Integer idUsuario) {
		return profesionalRepository.findByUsuario_Id(idUsuario);
	}

	// ✅ Sobrecarga que usa directamente el objeto Usuario
	@Override
	public Profesional buscarPorUsuarioId(Usuario usuario) {
		if (usuario != null && usuario.getId() != null) {
			return profesionalRepository.findByUsuario_Id(usuario.getId());
		}
		return null;
	}

	@Override
	public List<Profesional> buscarPorEspecialidad(String especialidad) {
		if (especialidad == null || especialidad.isBlank()) {
			return List.of();
		}
		return profesionalRepository.findByEspecialidadIgnoreCase(especialidad);
	}
}
