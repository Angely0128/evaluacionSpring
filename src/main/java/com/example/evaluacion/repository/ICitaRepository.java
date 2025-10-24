package com.example.evaluacion.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.evaluacion.model.Cita;

public interface ICitaRepository extends JpaRepository<Cita, Integer> {

	List<Cita> findByUsuarioId(Integer usuarioId);

	List<Cita> findByProfesionalId(Integer profesionalId);

	List<Cita> findByFechaHoraBetween(Date inicio, Date fin);

	List<Cita> findByEstado(String estado);

}
