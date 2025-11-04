package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.FuenteEntity;
import com.example.Trend_Today.servicios.FuenteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fuente")
public class FuenteController {

    private final FuenteService service;

    public FuenteController(FuenteService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<FuenteEntity> mostrarTodas() {
        return service.verTodasLasFuentes();
    }

    @PostMapping("/crear")
    public FuenteEntity crear(@RequestBody FuenteEntity fuenteEntity){
        return service.guardarFuente(fuenteEntity);
    }
}
