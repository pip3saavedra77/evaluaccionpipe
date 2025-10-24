package crudPipe.service.impl;

import crudPipe.model.servicio;
import crudPipe.repository.ServicioRepository;
import crudPipe.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public servicio guardarServicio(servicio servicio) {
        return servicioRepository.save(servicio);
    }

    @Override
    public List<servicio> obtenerTodosServicios() {
        return servicioRepository.findAll();
    }

    @Override
    public Optional<servicio> obtenerServicioPorId(Integer id) {
        return servicioRepository.findById(id);
    }

    @Override
    public servicio actualizarServicio(servicio servicio) {
        if (servicioRepository.existsById(servicio.getId())) {
            return servicioRepository.save(servicio);
        }
        return null;
    }

    @Override
    public void eliminarServicio(Integer id) {
        servicioRepository.deleteById(id);
    }
}