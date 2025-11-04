package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.ReporteContenidoEntity;
import com.example.Trend_Today.servicios.ReporteContenidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reporteContenido")
public class ReporteContenidoController {

    private final ReporteContenidoService service;

    public ReporteContenidoController(ReporteContenidoService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<ReporteContenidoEntity> mostrarTodos() {
        return service.verTodosLosReportesContenido();
    }

    @PostMapping("/crear")
    public ReporteContenidoEntity crear(@RequestBody ReporteContenidoEntity reporteContenidoEntity){
        return service.guardarReporteContenido(reporteContenidoEntity);
    }
}
