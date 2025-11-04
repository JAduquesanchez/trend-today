
package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.NotificacionEntity;
import com.example.Trend_Today.persistencia.repository.NotificacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    public NotificacionService(NotificacionRepository notificacionRepository) {
        this.notificacionRepository = notificacionRepository;
    }

    public List<NotificacionEntity> verTodasLasNotificaciones() {
        return notificacionRepository.findAll();
    }

    public NotificacionEntity guardarNotificacion(NotificacionEntity notificacionEntity) {
        return notificacionRepository.save(notificacionEntity);
    }
}
