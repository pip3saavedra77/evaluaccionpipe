package crudPipe.service;

import crudPipe.model.servicio;
import java.util.List;
import java.util.Optional;

public interface ServicioService {
	servicio guardarServicio(servicio servicio);

	List<servicio> obtenerTodosServicios();

	Optional<servicio> obtenerServicioPorId(Integer id);

	servicio actualizarServicio(servicio servicio);

	void eliminarServicio(Integer id);
}