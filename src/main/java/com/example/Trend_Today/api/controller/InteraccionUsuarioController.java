package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.InteraccionUsuarioEntity;
import com.example.Trend_Today.servicios.InteraccionUsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interaccionUsuario")
public class InteraccionUsuarioController {

    private final InteraccionUsuarioService service;

    public InteraccionUsuarioController(InteraccionUsuarioService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<InteraccionUsuarioEntity> mostrarTodas() {
        return service.verTodasLasInteracciones();
    }

    @PostMapping("/crear")
    public InteraccionUsuarioEntity crear(@RequestBody InteraccionUsuarioEntity interaccionUsuarioEntity){
        return service.guardarInteraccion(interaccionUsuarioEntity);
    }
}
