package com.example.evaluacion.service;

import com.example.evaluacion.model.Servicio;
import java.util.List;

public interface IServicioService {
	List<Servicio> listar();

	void guardar(Servicio servicio);

	Servicio obtenerPorId(Integer id);

	void eliminar(Integer id);
}
