package com.example.evaluacion.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
	
	Usuario findByEmail(String email);

}
