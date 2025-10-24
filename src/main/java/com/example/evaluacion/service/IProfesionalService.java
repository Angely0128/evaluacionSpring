package com.example.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.example.evaluacion.model.Profesional;

public interface IProfesionalService {

	List<Profesional> Profesionales();

	Optional<Profesional> finById(Integer id);

	Profesional save(Profesional profesional);

	void delete(Integer id);

	List<Profesional> findByEspecialidad(String especialidad);

}
