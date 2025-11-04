
package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.PerfilUsuarioEntity;
import com.example.Trend_Today.servicios.PerfilUsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/perfilUsuario")
public class PerfilUsuarioController {

    private final PerfilUsuarioService service;

    public PerfilUsuarioController(PerfilUsuarioService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<PerfilUsuarioEntity> mostrarTodos() {
        return service.verTodosLosPerfilesUsuario();
    }

    @PostMapping("/crear")
    public PerfilUsuarioEntity crear(@RequestBody PerfilUsuarioEntity perfilUsuarioEntity){
        return service.guardarPerfilUsuario(perfilUsuarioEntity);
    }
}
