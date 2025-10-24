package com.example.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Servicio;

public interface IServicioRepository extends JpaRepository<Servicio, Integer> {
	
	Servicio findByNombre(String nombre);

}
