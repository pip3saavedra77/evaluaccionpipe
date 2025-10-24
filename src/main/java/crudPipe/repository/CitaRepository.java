package crudPipe.repository;

import crudPipe.model.cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<cita, Integer> {
}