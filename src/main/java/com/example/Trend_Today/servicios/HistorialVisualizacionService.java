package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.HistorialVisualizacionEntity;
import com.example.Trend_Today.persistencia.repository.HistorialVisualizacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistorialVisualizacionService {

    private final HistorialVisualizacionRepository historialVisualizacionRepository;

    public HistorialVisualizacionService(HistorialVisualizacionRepository historialVisualizacionRepository) {
        this.historialVisualizacionRepository = historialVisualizacionRepository;
    }

    public List<HistorialVisualizacionEntity> verTodoElHistorial() {
        return historialVisualizacionRepository.findAll();
    }

    public HistorialVisualizacionEntity guardarHistorial(HistorialVisualizacionEntity historialVisualizacionEntity) {
        return historialVisualizacionRepository.save(historialVisualizacionEntity);
    }
}
