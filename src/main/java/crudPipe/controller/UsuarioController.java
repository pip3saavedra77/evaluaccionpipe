package crudPipe.controller;

import crudPipe.model.Usuario;
import crudPipe.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	// Método para registrar un nuevo usuario
	@PostMapping("/registrar")
	public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
		try {
			// Validar que el email no exista ya
			if (usuarioService.existeUsuarioPorEmail(usuario.getEmail())) {
				return ResponseEntity.badRequest().body("El email ya está registrado");
			}

			// Guardar el usuario
			Usuario usuarioGuardado = usuarioService.guardarUsuario(usuario);

			return ResponseEntity.status(HttpStatus.CREATED).body(usuarioGuardado);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error al registrar usuario: " + e.getMessage());
		}
	}

	// Método para obtener todos los usuarios
	@GetMapping
	public ResponseEntity<List<Usuario>> obtenerTodosUsuarios() {
		List<Usuario> usuarios = usuarioService.obtenerTodosUsuarios();
		return ResponseEntity.ok(usuarios);
	}

	// Método para obtener usuario por ID
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> obtenerUsuarioPorId(@PathVariable Integer id) {
		Optional<Usuario> usuario = usuarioService.obtenerUsuarioPorId(id);
		return usuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// Método para actualizar usuario
	@PutMapping("/{id}")
	public ResponseEntity<?> actualizarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
		try {
			usuario.setId(id); // Asegurar que el ID sea el correcto
			Usuario usuarioActualizado = usuarioService.actualizarUsuario(usuario);

			if (usuarioActualizado != null) {
				return ResponseEntity.ok(usuarioActualizado);
			} else {
				return ResponseEntity.notFound().build();
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error al actualizar usuario: " + e.getMessage());
		}
	}

	// Método para eliminar usuario
	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarUsuario(@PathVariable Integer id) {
		try {
			usuarioService.eliminarUsuario(id);
			return ResponseEntity.ok().body("Usuario eliminado correctamente");
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error al eliminar usuario: " + e.getMessage());
		}
	}
}