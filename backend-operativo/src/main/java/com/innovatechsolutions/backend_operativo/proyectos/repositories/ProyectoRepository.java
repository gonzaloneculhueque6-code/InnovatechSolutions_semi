package com.innovatechsolutions.backend_operativo.proyectos.repositories;

import com.innovatechsolutions.backend_operativo.proyectos.entities.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}