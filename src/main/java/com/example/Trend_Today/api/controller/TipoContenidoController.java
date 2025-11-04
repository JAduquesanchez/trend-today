package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.TipoContenidoEntity;
import com.example.Trend_Today.servicios.TipoContenidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipoContenido")
public class TipoContenidoController {

    private final TipoContenidoService service;

    public TipoContenidoController(TipoContenidoService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<TipoContenidoEntity> mostrarTodos() {
        return service.verTodosLosTiposContenido();
    }

    @PostMapping("/crear")
    public TipoContenidoEntity crear(@RequestBody TipoContenidoEntity tipoContenidoEntity){
        return service.guardarTipoContenido(tipoContenidoEntity);
    }
}
