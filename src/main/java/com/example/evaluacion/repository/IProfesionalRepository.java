package com.example.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Profesional;

public interface IProfesionalRepository extends JpaRepository<Profesional, Integer> {
	Profesional findByUsuario_Id(Integer idUsuario);

}
