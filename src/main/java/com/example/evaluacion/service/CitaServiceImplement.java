package com.example.evaluacion.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.repository.ICitaRepository;

@Service
public class CitaServiceImplement implements ICitaService {

	@Autowired
	private ICitaRepository citaRepository;

	@Override
	public List<Cita> Citas() {
		return citaRepository.findAll();
	}

	@Override
	public Optional<Cita> findById(Integer id) {
		return citaRepository.findById(id);
	}

	@Override
	public Cita save(Cita cita) {
		return citaRepository.save(cita);
	}

	@Override
	public void delete(Integer id) {
		citaRepository.deleteById(id);
	}

	@Override
	public List<Cita> findByUsuario(Integer usuarioId) {
		return citaRepository.findByUsuario_Id(usuarioId);
	}

	@Override
	public List<Cita> findByProfesional(Integer profesionalId) {
		return citaRepository.findByProfesional_Id(profesionalId);
	}

	@Override
	public List<Cita> findByRangoFechas(Date fechaInicio, Date fechaFin) {
		return citaRepository.findByFechaHoraBetween(fechaInicio, fechaFin);
	}

	@Override
	public List<Cita> findByEstado(String estado) {
		return citaRepository.findByEstado(estado);
	}

	@Override
	public List<Cita> findByFechahora(Date inicio, Date fin) {
		return citaRepository.findByFechaHoraBetween(inicio, fin);
	}

	@Override
	public List<Cita> listarPorProfesional(Integer idProfesional) {
		return citaRepository.findByProfesional_Id(idProfesional);
	}

	@Override
	public List<Cita> listarPorUsuario(Usuario u) {
		if (u == null || u.getId() == null) return List.of();
		return citaRepository.findByUsuario_Id(u.getId());
	}

}
