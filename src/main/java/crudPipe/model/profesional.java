package crudPipe.model;

import java.util.List;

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
public class profesional {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Integer id;
	private String especialidad;
	private String horario_disponible;

	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private Usuario usuario;
	@OneToMany(mappedBy = "profesional")
	private List<cita> cita;
	public profesional() {
		super();
		// TODO Auto-generated constructor stub
	}
	public profesional(Integer id, String especialidad, String horario_disponible, Usuario usuario,
			List<crudPipe.model.cita> cita) {
		super();
		this.id = id;
		this.especialidad = especialidad;
		this.horario_disponible = horario_disponible;
		this.usuario = usuario;
		this.cita = cita;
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
	public String getHorario_disponible() {
		return horario_disponible;
	}
	public void setHorario_disponible(String horario_disponible) {
		this.horario_disponible = horario_disponible;
	}
	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public List<cita> getCita() {
		return cita;
	}
	public void setCita(List<cita> cita) {
		this.cita = cita;
	}
	@Override
	public String toString() {
		return "profesional [id=" + id + ", especialidad=" + especialidad + ", horario_disponible=" + horario_disponible
				+ "]";
	}
	
	

}