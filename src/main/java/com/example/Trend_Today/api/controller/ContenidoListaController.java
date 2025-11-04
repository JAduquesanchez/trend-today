package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.ContenidoListaEntity;
import com.example.Trend_Today.servicios.ContenidoListaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contenidoLista")
public class ContenidoListaController {

    private final ContenidoListaService service;

    public ContenidoListaController(ContenidoListaService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<ContenidoListaEntity> mostrarTodos() {
        return service.verTodosLosContenidosLista();
    }

    @PostMapping("/crear")
    public ContenidoListaEntity crear(@RequestBody ContenidoListaEntity contenidoListaEntity){
        return service.guardarContenidoLista(contenidoListaEntity);
    }
}
