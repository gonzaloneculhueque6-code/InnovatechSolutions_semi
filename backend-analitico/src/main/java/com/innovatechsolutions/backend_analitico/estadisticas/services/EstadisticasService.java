package com.innovatechsolutions.backend_analitico.estadisticas.services;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class EstadisticasService {

    private final JdbcTemplate jdbcTemplate;

    public EstadisticasService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> obtenerProyectosPorEstado() {
        // Cuenta cuántos proyectos hay en cada estado (Ej: 3 "En Planificación", 1 "Finalizado")
        String sql = "SELECT estado, COUNT(*) as cantidad FROM proyectos GROUP BY estado";
        return jdbcTemplate.queryForList(sql);
    }
    
    public Integer obtenerTotalProyectos() {
        // Devuelve el número total de proyectos creados
        String sql = "SELECT COUNT(*) FROM proyectos";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
}