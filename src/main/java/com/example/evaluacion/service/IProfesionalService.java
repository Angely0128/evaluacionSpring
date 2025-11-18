package com.example.evaluacion.service;

import com.example.evaluacion.model.Profesional;
import com.example.evaluacion.model.Usuario;

import java.util.List;

public interface IProfesionalService {
	List<Profesional> listar();

	void guardar(Profesional profesional);

	Profesional obtenerPorId(Integer id);

	void eliminar(Integer id);

	Profesional buscarPorUsuarioId(Usuario usuario);

	Profesional buscarPorUsuarioId(Integer idUsuario);

	List<Profesional> buscarPorEspecialidad(String especialidad);
}
