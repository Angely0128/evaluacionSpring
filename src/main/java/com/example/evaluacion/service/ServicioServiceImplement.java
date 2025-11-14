package com.example.evaluacion.service;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.repository.IServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicioServiceImplement implements IServicioService {

	@Autowired
	private IServicioRepository servicioRepository;

	@Override
	public List<Servicio> listar() {
		return servicioRepository.findAll();
	}

	@Override
	public void guardar(Servicio servicio) {
		servicioRepository.save(servicio);
	}

	@Override
	public Servicio obtenerPorId(Integer id) {
		return servicioRepository.findById(id).orElse(null);
	}

	@Override
	public void eliminar(Integer id) {
		servicioRepository.deleteById(id);
	}
	
}
