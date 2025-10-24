package com.example.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.example.evaluacion.model.Usuario;

public interface IUsuarioService {
	
	public Usuario save(Usuario usuario);

	public Optional<Usuario> get(Integer id);

	public void update(Usuario usuario);

	public void delete(Integer id);

	Optional<Usuario> findById(Integer id);

	Usuario findByEmail(String email);

	List<Usuario> findAll();

	public void registrarUsuario(Usuario usuario);

}
