package crudPipe.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cita")
public class cita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Integer id;
	private String fecha_hora;
	private String estado;

	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private Usuario usuario;
	@ManyToOne
	@JoinColumn(name = "profesional_id")
	private profesional profesional;
	@ManyToOne
	@JoinColumn(name = "servicio_id")
	private servicio servicio;
	public cita() {
		super();
		// TODO Auto-generated constructor stub
	}
	public cita(Integer id, String fecha_hora, String estado, Usuario usuario, crudPipe.model.profesional profesional,
			crudPipe.model.servicio servicio) {
		super();
		this.id = id;
		this.fecha_hora = fecha_hora;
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
	public String getFecha_hora() {
		return fecha_hora;
	}
	public void setFecha_hora(String fecha_hora) {
		this.fecha_hora = fecha_hora;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public profesional getProfesional() {
		return profesional;
	}
	public void setProfesional(profesional profesional) {
		this.profesional = profesional;
	}
	public servicio getServicio() {
		return servicio;
	}
	public void setServicio(servicio servicio) {
		this.servicio = servicio;
	}
	@Override
	public String toString() {
		return "cita [id=" + id + ", fecha_hora=" + fecha_hora + ", estado=" + estado + "]";
	}
	
	

	

}
