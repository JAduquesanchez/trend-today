package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.ComentarioEntity;
import com.example.Trend_Today.servicios.ComentarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comentario")
public class ComentarioController {

    private final ComentarioService service;

    public ComentarioController(ComentarioService service) {
        this.service = service;
    }
    @GetMapping("/all")
    public List<ComentarioEntity> mostrarTodos() {
        return service.verTodosLosComentarios();
    }

    @PostMapping("/crear")
    public ComentarioEntity crear(@RequestBody ComentarioEntity comentarioEntity) {
        return service.guardarComentario(comentarioEntity);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarComentario(id);
    }
}
