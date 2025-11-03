package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.ComentarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComentarioRepository extends JpaRepository<ComentarioEntity, Long> {}
