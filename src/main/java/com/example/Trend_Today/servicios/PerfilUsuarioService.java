
package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.PerfilUsuarioEntity;
import com.example.Trend_Today.persistencia.repository.PerfilUsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfilUsuarioService {

    private final PerfilUsuarioRepository perfilUsuarioRepository;

    public PerfilUsuarioService(PerfilUsuarioRepository perfilUsuarioRepository) {
        this.perfilUsuarioRepository = perfilUsuarioRepository;
    }

    public List<PerfilUsuarioEntity> verTodosLosPerfilesUsuario() {
        return perfilUsuarioRepository.findAll();
    }

    public PerfilUsuarioEntity guardarPerfilUsuario(PerfilUsuarioEntity perfilUsuarioEntity) {
        return perfilUsuarioRepository.save(perfilUsuarioEntity);
    }
}
