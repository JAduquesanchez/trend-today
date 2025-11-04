package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.TendenciaEntity;
import com.example.Trend_Today.persistencia.repository.TendenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TendenciaService {

    private final TendenciaRepository tendenciaRepository;

    public TendenciaService(TendenciaRepository tendenciaRepository) {
        this.tendenciaRepository = tendenciaRepository;
    }

    public List<TendenciaEntity> verTodasLasTendencias() {
        return tendenciaRepository.findAll();
    }

    public TendenciaEntity guardarTendencia(TendenciaEntity tendenciaEntity) {
        return tendenciaRepository.save(tendenciaEntity);
    }
}
