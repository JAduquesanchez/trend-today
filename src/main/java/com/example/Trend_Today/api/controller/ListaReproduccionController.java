package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.ListaReproduccionEntity;
import com.example.Trend_Today.servicios.ListaReproduccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listaReproduccion")
public class ListaReproduccionController {

    private final ListaReproduccionService service;

    public ListaReproduccionController(ListaReproduccionService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<ListaReproduccionEntity> mostrarTodos() {
        return service.verTodasLasListasReproduccion();
    }

    @PostMapping("/crear")
    public ListaReproduccionEntity crear(@RequestBody ListaReproduccionEntity listaReproduccionEntity){
        return service.guardarListaReproduccion(listaReproduccionEntity);
    }
}
