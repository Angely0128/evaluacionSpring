package com.example.evaluacion.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@Entity
@Table(name = "citas")
public class Cita {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Temporal(TemporalType.TIMESTAMP)
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	@Column(name = "fecha_hora")
	private Date fechaHora;
	private String estado;

	// Motivo opcional en caso de cancelación
	@Column(length = 500)
	private String motivoCancelacion;

	// Trazabilidad básica
	@Temporal(TemporalType.TIMESTAMP)
	private Date creadaEn;

	@Temporal(TemporalType.TIMESTAMP)
	private Date actualizadaEn;

	@ManyToOne
	private Usuario usuario;

	@ManyToOne
	private Profesional profesional;

	@ManyToOne
	private Servicio servicio;

	public Cita() {
	}

	public Cita(Integer id, Date fechaHora, String estado, Usuario usuario, Profesional profesional,
			Servicio servicio) {
		super();
		this.id = id;
		this.fechaHora = fechaHora;
		this.estado = estado;
		this.usuario = usuario;
		this.profesional = profesional;
		this.servicio = servicio;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Date getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(Date fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMotivoCancelacion() {
		return motivoCancelacion;
	}

	public void setMotivoCancelacion(String motivoCancelacion) {
		this.motivoCancelacion = motivoCancelacion;
	}

	public Date getCreadaEn() {
		return creadaEn;
	}

	public void setCreadaEn(Date creadaEn) {
		this.creadaEn = creadaEn;
	}

	public Date getActualizadaEn() {
		return actualizadaEn;
	}

	public void setActualizadaEn(Date actualizadaEn) {
		this.actualizadaEn = actualizadaEn;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Profesional getProfesional() {
		return profesional;
	}

	public void setProfesional(Profesional profesional) {
		this.profesional = profesional;
	}

	public Servicio getServicio() {
		return servicio;
	}

	public void setServicio(Servicio servicio) {
		this.servicio = servicio;
	}

	@PrePersist
	protected void onCreate() {
		Date now = new Date();
		this.creadaEn = now;
		this.actualizadaEn = now;
	}

	@PreUpdate
	protected void onUpdate() {
		this.actualizadaEn = new Date();
	}

	@Override
	public String toString() {
		return "Cita [id=" + id + ", fechaHora=" + fechaHora + ", estado=" + estado + ", motivoCancelacion="
				+ motivoCancelacion + ", usuario=" + usuario + ", profesional=" + profesional + ", servicio=" + servicio
				+ ", creadaEn=" + creadaEn + ", actualizadaEn=" + actualizadaEn + "]";
	}

	

}
