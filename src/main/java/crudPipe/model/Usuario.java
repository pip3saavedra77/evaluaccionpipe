package crudPipe.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "usuario")
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Integer id;
	private String nombre;
	private String email;
	private String password;
	private String telefono;
	private String fecha_registro;

	@OneToMany(mappedBy = "usuario")
	private List<profesional> profesional;
	@OneToMany(mappedBy = "usuario")
	private List<cita> cita;

	public Usuario() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Usuario(Integer id, String nombre, String email, String password, String telefono, String fecha_registro,
			List<crudPipe.model.profesional> profesional, List<crudPipe.model.cita> cita) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.password = password;
		this.telefono = telefono;
		this.fecha_registro = fecha_registro;
		this.profesional = profesional;
		this.cita = cita;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getFecha_registro() {
		return fecha_registro;
	}

	public void setFecha_registro(String fecha_registro) {
		this.fecha_registro = fecha_registro;
	}

	public List<profesional> getProfesional() {
		return profesional;
	}

	public void setProfesional(List<profesional> profesional) {
		this.profesional = profesional;
	}

	public List<cita> getCita() {
		return cita;
	}

	public void setCita(List<cita> cita) {
		this.cita = cita;
	}

	@Override
	public String toString() {
		return "Usuario [id=" + id + ", nombre=" + nombre + ", email=" + email + ", password=" + password
				+ ", telefono=" + telefono + ", fecha_registro=" + fecha_registro + "]";
	}

}