// NotificacionController.java
package com.example.Trend_Today.api.controller;

import com.example.Trend_Today.persistencia.entity.NotificacionEntity;
import com.example.Trend_Today.servicios.NotificacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notificacion")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<NotificacionEntity> mostrarTodas() {
        return service.verTodasLasNotificaciones();
    }

    @PostMapping("/crear")
    public NotificacionEntity crear(@RequestBody NotificacionEntity notificacionEntity){
        return service.guardarNotificacion(notificacionEntity);
    }
}
