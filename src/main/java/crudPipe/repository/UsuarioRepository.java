package crudPipe.repository;

import crudPipe.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
	// Método para buscar por email
	Usuario findByEmail(String email);

	// Método para verificar si existe un usuario con ese email
	boolean existsByEmail(String email);
}