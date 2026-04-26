package com.innovatechsolutions.backend_operativo.proyectos.controllers;

import com.innovatechsolutions.backend_operativo.proyectos.entities.Proyecto;
import com.innovatechsolutions.backend_operativo.proyectos.services.ProyectoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * CONTROLADOR CORREGIDO
 * 1. @CrossOrigin permite que Vue (que está en otro puerto) pueda hacer peticiones.
 * 2. @RequestMapping("/proyectos") se suma al context-path de tu aplicación.
 */
@CrossOrigin(origins = "http://localhost:3000") 
@RestController
@RequestMapping("/proyectos") 
public class ProyectoController {

    private final ProyectoService proyectoService;

    public ProyectoController(ProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    // GET: http://localhost:4001/api/v1/operativo/proyectos
    @GetMapping
    public List<Proyecto> listarProyectos() {
        return proyectoService.obtenerTodos();
    }

    // GET: http://localhost:4001/api/v1/operativo/proyectos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> obtenerProyecto(@PathVariable Long id) {
        Optional<Proyecto> proyecto = proyectoService.obtenerPorId(id);
        return proyecto.map(ResponseEntity::ok)
                       .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: http://localhost:4001/api/v1/operativo/proyectos
    @PostMapping
    public Proyecto crearProyecto(@RequestBody Proyecto proyecto) {
        return proyectoService.guardarProyecto(proyecto);
    }

    // DELETE: http://localhost:4001/api/v1/operativo/proyectos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProyecto(@PathVariable Long id) {
        proyectoService.eliminarProyecto(id);
        return ResponseEntity.noContent().build(); 
    }
}