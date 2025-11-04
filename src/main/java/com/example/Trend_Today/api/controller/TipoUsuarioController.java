package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.TipoUsuarioEntity;
import com.example.Trend_Today.servicios.TipoUsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipoUsuario")
public class TipoUsuarioController {

    private final TipoUsuarioService service;

    public TipoUsuarioController(TipoUsuarioService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<TipoUsuarioEntity> mostrarTodos() {
        return service.verTodosLosTiposUsuario();
    }

    @PostMapping("/crear")
    public TipoUsuarioEntity crear(@RequestBody TipoUsuarioEntity tipoUsuarioEntity){
        return service.guardarTipoUsuario(tipoUsuarioEntity);
    }
}
