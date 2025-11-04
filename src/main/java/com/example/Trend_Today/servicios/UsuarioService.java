package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.UsuarioEntity;
import com.example.Trend_Today.persistencia.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioEntity> verTodosLosUsuarios() {
        return usuarioRepository.findAll();
    }

    public UsuarioEntity guardarUsuario(UsuarioEntity usuarioEntity) {
        return usuarioRepository.save(usuarioEntity);
    }
}
