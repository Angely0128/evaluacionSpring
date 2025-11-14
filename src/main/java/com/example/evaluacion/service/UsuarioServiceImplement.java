package com.example.evaluacion.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.evaluacion.model.Usuario;
import com.example.evaluacion.repository.IUsuarioRepository;

@Service
public class UsuarioServiceImplement implements IUsuarioService {

	@Autowired
	private IUsuarioRepository usuarioRepository;

	@Override
	public Usuario registrarUsuario(Usuario usuario) {

		if (usuarioRepository.findByEmail(usuario.getEmail()) != null) {
			throw new RuntimeException("El correo ya está registrado.");
		}
		usuario.setFecharegistro(new Date());
		return usuarioRepository.save(usuario);
	}

	@Override
	public Usuario login(String email, String password) {
		return usuarioRepository.findByEmailAndPassword(email, password);
	}

	@Override
	public List<Usuario> listar() {
		return usuarioRepository.findAll();
	}

	@Override
	public Usuario buscarPorId(Integer id) {
		return usuarioRepository.findById(id).orElse(null);
	}

	@Override
	public Usuario buscarPorEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	@Override
	public void guardar(Usuario usuario) {
		usuarioRepository.save(usuario);
	}

	@Override
	public void eliminar(Integer id) {
		usuarioRepository.deleteById(id);
	}

	@Override
	public Usuario obtenerPorId(Integer usuarioId) {
		return usuarioRepository.findById(usuarioId).orElse(null);
	}
}
