package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.ContenidoListaEntity;
import com.example.Trend_Today.persistencia.repository.ContenidoListaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContenidoListaService {

    private final ContenidoListaRepository contenidoListaRepository;

    public ContenidoListaService(ContenidoListaRepository contenidoListaRepository) {
        this.contenidoListaRepository = contenidoListaRepository;
    }

    public List<ContenidoListaEntity> verTodosLosContenidosLista() {
        return contenidoListaRepository.findAll();
    }

    public ContenidoListaEntity guardarContenidoLista(ContenidoListaEntity contenidoListaEntity) {
        return contenidoListaRepository.save(contenidoListaEntity);
    }
}
