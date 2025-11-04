package com.example.Trend_Today.servicios;

import com.example.Trend_Today.persistencia.entity.CategoriaEntity;
import com.example.Trend_Today.persistencia.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaEntity> verTodasLasCategorias() {
        return categoriaRepository.findAll();
    }

    public CategoriaEntity guardarCategoria(CategoriaEntity categoriaEntity) {
        return categoriaRepository.save(categoriaEntity);
    }
}
