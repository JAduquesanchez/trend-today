package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.ComentarioEntity;
import com.example.Trend_Today.persistencia.repository.ComentarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }


    public List<ComentarioEntity> verTodosLosComentarios() {
        return comentarioRepository.findAll();
    }


    public ComentarioEntity guardarComentario(ComentarioEntity comentarioEntity) {
        return comentarioRepository.save(comentarioEntity);
    }

    public void eliminarComentario(Long id) {
        comentarioRepository.deleteById(id);
    }
}
