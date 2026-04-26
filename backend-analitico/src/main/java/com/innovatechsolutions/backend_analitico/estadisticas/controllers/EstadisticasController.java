package com.innovatechsolutions.backend_analitico.estadisticas.controllers;

import com.innovatechsolutions.backend_analitico.estadisticas.services.EstadisticasService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
// OJO AQUÍ: Asegúrate de que el puerto coincida con el que usa tu frontend-directivos (usualmente 3001 o 5173 en Vite)
@CrossOrigin(origins = "http://localhost:3001") 
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/proyectos-por-estado")
    public List<Map<String, Object>> obtenerProyectosPorEstado() {
        return estadisticasService.obtenerProyectosPorEstado();
    }
    
    @GetMapping("/total-proyectos")
    public Integer obtenerTotalProyectos() {
        return estadisticasService.obtenerTotalProyectos();
    }
}