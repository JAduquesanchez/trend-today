package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.ContenidoEntity;
import com.example.Trend_Today.persistencia.repository.ContenidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContenidoService {

    private final ContenidoRepository contenidoRepository;

    public ContenidoService(ContenidoRepository contenidoRepository) {
        this.contenidoRepository = contenidoRepository;
    }

    public List<ContenidoEntity> verTodosLosContenidos() {
        return contenidoRepository.findAll();
    }

    public ContenidoEntity guardarContenido(ContenidoEntity contenidoEntity) {
        return contenidoRepository.save(contenidoEntity);
    }
}
