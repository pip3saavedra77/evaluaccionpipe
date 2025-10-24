package crudPipe.controller;

import crudPipe.model.Usuario;
import crudPipe.model.servicio;
import crudPipe.service.UsuarioService;
import crudPipe.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ViewController {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ServicioService servicioService;

	// Clase interna para las estadísticas
	public static class Stats {
		private long usuariosCount;
		private long profesionalesCount;
		private long serviciosCount;
		private long citasCount;

		public Stats(long usuariosCount, long profesionalesCount, long serviciosCount, long citasCount) {
			this.usuariosCount = usuariosCount;
			this.profesionalesCount = profesionalesCount;
			this.serviciosCount = serviciosCount;
			this.citasCount = citasCount;
		}

		public long getUsuariosCount() {
			return usuariosCount;
		}

		public long getProfesionalesCount() {
			return profesionalesCount;
		}

		public long getServiciosCount() {
			return serviciosCount;
		}

		public long getCitasCount() {
			return citasCount;
		}
	}

	// Página principal con estadísticas
	@GetMapping("/")
	public String index(Model model) {
		long usuariosCount = usuarioService.obtenerTodosUsuarios().size();
		long profesionalesCount = 0L;
		long serviciosCount = 0L;
		long citasCount = 0L;

		Stats stats = new Stats(usuariosCount, profesionalesCount, serviciosCount, citasCount);
		model.addAttribute("stats", stats);

		return "index";
	}

	// Página de login (GET)
	@GetMapping("/login")
	public String login(Model model) {
		return "login";
	}

	// Procesar login (POST) - Redirigir al panel profesional
	@PostMapping("/login")
	public String procesarLogin(@RequestParam String email, @RequestParam String password,
			RedirectAttributes redirectAttributes) {
		try {
			// Buscar usuario por email
			Usuario usuario = usuarioService.obtenerUsuarioPorEmail(email);

			if (usuario != null && usuario.getPassword().equals(password)) {
				// Login exitoso - redirigir al panel profesional
				redirectAttributes.addFlashAttribute("success", "¡Bienvenido " + usuario.getNombre() + "!");
				return "redirect:/panel-profesional";
			} else {
				// Credenciales incorrectas
				redirectAttributes.addFlashAttribute("error", "Email o contraseña incorrectos");
				return "redirect:/login";
			}

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Error al iniciar sesión: " + e.getMessage());
			return "redirect:/login";
		}
	}

	// Página de registro (GET)
	@GetMapping("/registro")
	public String registro(Model model) {
		model.addAttribute("usuario", new Usuario());
		return "registro";
	}

	// Procesar registro (POST)
	@PostMapping("/registro")
	public String procesarRegistro(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
		try {
			// Validar que el email no exista
			if (usuarioService.existeUsuarioPorEmail(usuario.getEmail())) {
				redirectAttributes.addFlashAttribute("error", "El email ya está registrado");
				return "redirect:/registro";
			}

			// Guardar el usuario
			usuarioService.guardarUsuario(usuario);

			redirectAttributes.addFlashAttribute("success", "Usuario registrado exitosamente");
			return "redirect:/login";

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Error al registrar usuario: " + e.getMessage());
			return "redirect:/registro";
		}
	}

	// Panel profesional
	@GetMapping("/panel-profesional")
	public String panelProfesional(Model model) {
		List<servicio> servicios = servicioService.obtenerTodosServicios();
		model.addAttribute("servicios", servicios);
		model.addAttribute("servicio", new servicio()); // Para el formulario de agregar
		return "panel-profesional";
	}

	// Agregar nuevo servicio
	@PostMapping("/servicios/agregar")
	public String agregarServicio(@ModelAttribute servicio servicio, RedirectAttributes redirectAttributes) {
		try {
			servicioService.guardarServicio(servicio);
			redirectAttributes.addFlashAttribute("success", "Servicio agregado exitosamente");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Error al agregar servicio: " + e.getMessage());
		}
		return "redirect:/panel-profesional";
	}

	// Eliminar servicio
	@PostMapping("/servicios/eliminar/{id}")
	public String eliminarServicio(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
		try {
			servicioService.eliminarServicio(id);
			redirectAttributes.addFlashAttribute("success", "Servicio eliminado exitosamente");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Error al eliminar servicio: " + e.getMessage());
		}
		return "redirect:/panel-profesional";
	}

	// Agregar este método para editar servicio
	@PostMapping("/servicios/editar/{id}")
	public String editarServicio(@PathVariable Integer id, @ModelAttribute servicio servicio,
			RedirectAttributes redirectAttributes) {
		try {
			servicio.setId(id); // Asegurar que se mantenga el mismo ID
			servicioService.actualizarServicio(servicio);
			redirectAttributes.addFlashAttribute("success", "Servicio actualizado exitosamente");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "Error al actualizar servicio: " + e.getMessage());
		}
		return "redirect:/panel-profesional";
	}
}