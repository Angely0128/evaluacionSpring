package com.example.evaluacion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.evaluacion.model.Servicio;
import com.example.evaluacion.repository.IServicioRepository;

@Service
public class ServicioServiceImplement implements IServicioService {

	@Autowired
	private IServicioRepository servicioRepository;

	@Override
	public Servicio save(Servicio servicio) {
		// TODO Auto-generated method stub
		return servicioRepository.save(servicio);
	}

	@Override
	public Optional<Servicio> get(Integer id) {
		// TODO Auto-generated method stub
		return servicioRepository.findById(id);
	}

	@Override
	public void update(Servicio servicio) {
		// TODO Auto-generated method stub
		servicioRepository.save(servicio);
	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		servicioRepository.deleteById(id);
	}

	@Override
	public List<Servicio> findAll() {
		// TODO Auto-generated method stub
		return servicioRepository.findAll();
	}

}
