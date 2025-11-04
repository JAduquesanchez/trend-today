package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.ContenidoEntity;
import com.example.Trend_Today.servicios.ContenidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/TI")
public class ContenidoController {

    private final ContenidoService service;

    public ContenidoController(ContenidoService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<ContenidoEntity> mostrarTodos() {
        return service.verTodosLosContenidos();
    }

    @PostMapping("/crearTi")
    public ContenidoEntity crear(@RequestBody ContenidoEntity contenidoEntity){
        return service.guardarContenido(contenidoEntity);
    }
}
