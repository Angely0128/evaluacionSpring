package com.example.evaluacion.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Cita;

public interface ICitaRepository extends JpaRepository<Cita, Integer> {

	List<Cita> findByUsuario_Id(Integer usuarioId);

	List<Cita> findByProfesional_Id(Integer profesionalId);

	List<Cita> findByFechaHoraBetween(Date inicio, Date fin);

	List<Cita> findByEstado(String estado);
	

}
