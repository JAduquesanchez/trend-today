package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.HistorialVisualizacionEntity;
import com.example.Trend_Today.servicios.HistorialVisualizacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historial")
public class HistorialVisualizacionController {

    private final HistorialVisualizacionService service;

    public HistorialVisualizacionController(HistorialVisualizacionService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<HistorialVisualizacionEntity> mostrarTodo() {
        return service.verTodoElHistorial();
    }

    @PostMapping("/crear")
    public HistorialVisualizacionEntity crear(@RequestBody HistorialVisualizacionEntity historialVisualizacionEntity){
        return service.guardarHistorial(historialVisualizacionEntity);
    }
}
