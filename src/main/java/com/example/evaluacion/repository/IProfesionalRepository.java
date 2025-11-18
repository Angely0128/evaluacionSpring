package com.example.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.example.evaluacion.model.Profesional;

public interface IProfesionalRepository extends JpaRepository<Profesional, Integer> {
	Profesional findByUsuario_Id(Integer idUsuario);

	List<Profesional> findByEspecialidadIgnoreCase(String especialidad);

}
