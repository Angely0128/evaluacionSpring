package com.example.evaluacion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.repository.IProfesionalRepository;

@Service
public class ProfesionalServiceImplement implements IProfesionalService {
	@Autowired
	private IProfesionalRepository profesionalRepository;

	@Override
	public List<Profesional> Profesionales() {
		return profesionalRepository.findAll();
	}

	@Override
	public Optional<Profesional> finById(Integer id) {
		return profesionalRepository.findById(id);
	}

	@Override
	public Profesional save(Profesional profesional) {
		return profesionalRepository.save(profesional);
	}

	@Override
	public void delete(Integer id) {
		profesionalRepository.deleteById(id);
	}

	@Override
	public List<Profesional> findByEspecialidad(String especialidad) {
		return profesionalRepository.findByEspecialidad(especialidad);
	}
}
