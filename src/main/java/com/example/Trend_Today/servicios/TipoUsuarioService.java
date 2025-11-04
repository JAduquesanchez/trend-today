package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.TipoUsuarioEntity;
import com.example.Trend_Today.persistencia.repository.TipoUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoUsuarioService {

    private final TipoUsuarioRepository tipoUsuarioRepository;

    public TipoUsuarioService(TipoUsuarioRepository tipoUsuarioRepository) {
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    public List<TipoUsuarioEntity> verTodosLosTiposUsuario() {
        return tipoUsuarioRepository.findAll();
    }

    public TipoUsuarioEntity guardarTipoUsuario(TipoUsuarioEntity tipoUsuarioEntity) {
        return tipoUsuarioRepository.save(tipoUsuarioEntity);
    }
}
