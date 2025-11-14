package com.example.evaluacion.service;

import com.example.evaluacion.model.Usuario;
import java.util.List;

public interface IUsuarioService {
	List<Usuario> listar();

	Usuario buscarPorId(Integer id);

	Usuario buscarPorEmail(String email);

	void guardar(Usuario usuario);

	void eliminar(Integer id);

	Usuario login(String email, String password);

	Usuario registrarUsuario(Usuario usuario);

	Usuario obtenerPorId(Integer usuarioId);
}
