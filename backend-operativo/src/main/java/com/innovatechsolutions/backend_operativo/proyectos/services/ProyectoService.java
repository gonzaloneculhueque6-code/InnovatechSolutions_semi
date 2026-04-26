package com.innovatechsolutions.backend_operativo.proyectos.services;

import com.innovatechsolutions.backend_operativo.proyectos.entities.Proyecto;
import com.innovatechsolutions.backend_operativo.proyectos.repositories.ProyectoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    public List<Proyecto> obtenerTodos() {
        return proyectoRepository.findAll();
    }

    public Optional<Proyecto> obtenerPorId(Long id) {
        return proyectoRepository.findById(id);
    }

    public Proyecto guardarProyecto(Proyecto proyecto) {
        if (proyecto.getEstado() == null || proyecto.getEstado().isEmpty()) {
            proyecto.setEstado("En Planificación");
        }
        
        if (proyecto.getFechaInicio() == null) {
            proyecto.setFechaInicio(LocalDate.now());
        }

        return proyectoRepository.save(proyecto);
    }

    public void eliminarProyecto(Long id) {
        proyectoRepository.deleteById(id);
    }
}