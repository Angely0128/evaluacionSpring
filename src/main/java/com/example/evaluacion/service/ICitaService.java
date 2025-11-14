package com.example.evaluacion.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.example.evaluacion.model.Cita;
import com.example.evaluacion.model.Usuario;

public interface ICitaService {
	List<Cita> Citas();

	Optional<Cita> findById(Integer id);

	Cita save(Cita cita);

	void delete(Integer id);

	List<Cita> findByUsuario(Integer usuarioId);

	List<Cita> findByProfesional(Integer profesionalId);

	List<Cita> findByFechahora(Date inicio, Date fin);

	List<Cita> findByEstado(String estado);

	List<Cita> findByRangoFechas(Date fechaInicio, Date fechaFin);

	List<Cita> listarPorProfesional(Integer idProfesional);

	List<Cita> listarPorUsuario(Usuario u);


	

}
