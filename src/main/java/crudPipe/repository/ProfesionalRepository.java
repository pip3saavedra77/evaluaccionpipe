package crudPipe.repository;

import crudPipe.model.profesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesionalRepository extends JpaRepository<profesional, Integer> {
}