package com.example.evaluacion.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Profesional;

public interface IProfesionalRepository extends JpaRepository<Profesional, Integer>{
	
	List<Profesional> findByEspecialidad (String especialidad);
	


}
