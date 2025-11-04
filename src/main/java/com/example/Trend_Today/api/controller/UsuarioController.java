package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.UsuarioEntity;
import com.example.Trend_Today.servicios.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<UsuarioEntity> mostrarTodos() {
        return service.verTodosLosUsuarios();
    }

    @PostMapping("/crear")
    public UsuarioEntity crear(@RequestBody UsuarioEntity usuarioEntity){
        return service.guardarUsuario(usuarioEntity);
    }
}
