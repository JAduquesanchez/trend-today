package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.TendenciaEntity;
import com.example.Trend_Today.servicios.TendenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tendencia")
public class TendenciaController {

    private final TendenciaService service;

    public TendenciaController(TendenciaService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<TendenciaEntity> mostrarTodas() {
        return service.verTodasLasTendencias();
    }

    @PostMapping("/crear")
    public TendenciaEntity crear(@RequestBody TendenciaEntity tendenciaEntity){
        return service.guardarTendencia(tendenciaEntity);
    }
}
