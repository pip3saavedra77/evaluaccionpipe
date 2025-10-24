package crudPipe.service;

import crudPipe.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
	Usuario guardarUsuario(Usuario usuario);

	List<Usuario> obtenerTodosUsuarios();

	Optional<Usuario> obtenerUsuarioPorId(Integer id);

	Usuario actualizarUsuario(Usuario usuario);

	void eliminarUsuario(Integer id);

	boolean existeUsuarioPorEmail(String email);

	// Agregar este método para buscar por email
	Usuario obtenerUsuarioPorEmail(String email);
}