package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.CategoriaEntity;
import com.example.Trend_Today.servicios.CategoriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<CategoriaEntity> mostrarTodas() {
        return service.verTodasLasCategorias();
    }

    @PostMapping("/crear")
    public CategoriaEntity crear(@RequestBody CategoriaEntity categoriaEntity){
        return service.guardarCategoria(categoriaEntity);
    }
}
