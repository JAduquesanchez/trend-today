package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.TipoContenidoEntity;
import com.example.Trend_Today.persistencia.repository.TipoContenidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoContenidoService {

    private final TipoContenidoRepository tipoContenidoRepository;

    public TipoContenidoService(TipoContenidoRepository tipoContenidoRepository) {
        this.tipoContenidoRepository = tipoContenidoRepository;
    }

    public List<TipoContenidoEntity> verTodosLosTiposContenido() {
        return tipoContenidoRepository.findAll();
    }

    public TipoContenidoEntity guardarTipoContenido(TipoContenidoEntity tipoContenidoEntity) {
        return tipoContenidoRepository.save(tipoContenidoEntity);
    }
}
