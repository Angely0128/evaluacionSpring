package com.example.evaluacion.model;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesional")
public class Profesional {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String especialidad;
	@Column(name = "horario_disponible")
	private Date horariodisponible;
	
	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private Usuario usuario;

	@OneToMany(mappedBy = "profesional")
	private List<Cita> citas;

	public Profesional() {

	}

	public Profesional(Integer id, String especialidad, Date horariodisponible, Usuario usuario, List<Cita> citas) {
		super();
		this.id = id;
		this.especialidad = especialidad;
		this.horariodisponible = horariodisponible;
		this.usuario = usuario;
		this.citas = citas;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public Date getHorariodisponible() {
		return horariodisponible;
	}

	public void setHorariodisponible(Date horariodisponible) {
		this.horariodisponible = horariodisponible;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<Cita> getCitas() {
		return citas;
	}

	public void setCitas(List<Cita> citas) {
		this.citas = citas;
	}

	@Override
	public String toString() {
		return "Profesional [id=" + id + ", especialidad=" + especialidad + ", horariodisponible=" + horariodisponible
				+ "]";
	}

	public Integer getIdProfesional() {
		return this.id;
	}

	public void setHorariodisponible(LocalDateTime localDateTime) {
		if (localDateTime != null) {
			this.horariodisponible = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
		}
	}

}
