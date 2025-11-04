package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.InteraccionUsuarioEntity;
import com.example.Trend_Today.persistencia.repository.InteraccionUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InteraccionUsuarioService {

    private final InteraccionUsuarioRepository interaccionUsuarioRepository;

    public InteraccionUsuarioService(InteraccionUsuarioRepository interaccionUsuarioRepository) {
        this.interaccionUsuarioRepository = interaccionUsuarioRepository;
    }

    public List<InteraccionUsuarioEntity> verTodasLasInteracciones() {
        return interaccionUsuarioRepository.findAll();
    }

    public InteraccionUsuarioEntity guardarInteraccion(InteraccionUsuarioEntity interaccionUsuarioEntity) {
        return interaccionUsuarioRepository.save(interaccionUsuarioEntity);
    }
}
