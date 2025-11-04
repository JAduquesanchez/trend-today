package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.FuenteEntity;
import com.example.Trend_Today.persistencia.repository.FuenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuenteService {

    private final FuenteRepository fuenteRepository;

    public FuenteService(FuenteRepository fuenteRepository) {
        this.fuenteRepository = fuenteRepository;
    }

    public List<FuenteEntity> verTodasLasFuentes() {
        return fuenteRepository.findAll();
    }

    public FuenteEntity guardarFuente(FuenteEntity fuenteEntity) {
        return fuenteRepository.save(fuenteEntity);
    }
}
