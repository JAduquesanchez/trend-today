package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.ListaReproduccionEntity;
import com.example.Trend_Today.persistencia.repository.ListaReproduccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListaReproduccionService {

    private final ListaReproduccionRepository listaReproduccionRepository;

    public ListaReproduccionService(ListaReproduccionRepository listaReproduccionRepository) {
        this.listaReproduccionRepository = listaReproduccionRepository;
    }

    public List<ListaReproduccionEntity> verTodasLasListasReproduccion() {
        return listaReproduccionRepository.findAll();
    }

    public ListaReproduccionEntity guardarListaReproduccion(ListaReproduccionEntity listaReproduccionEntity) {
        return listaReproduccionRepository.save(listaReproduccionEntity);
    }
}
