package crudPipe.repository;

import crudPipe.model.servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicioRepository extends JpaRepository<servicio, Integer> {
	// Puedes agregar métodos personalizados si los necesitas
}