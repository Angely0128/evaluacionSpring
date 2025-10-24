package com.example.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.example.evaluacion.model.Servicio;

public interface IServicioService {
	public Servicio save(Servicio servicio);

	public Optional<Servicio> get(Integer id);

	public void update(Servicio servicio);

	public void delete(Integer id);

	public List<Servicio> findAll();

}
