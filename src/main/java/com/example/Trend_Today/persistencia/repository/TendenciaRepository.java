package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.TendenciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TendenciaRepository extends JpaRepository<TendenciaEntity, Long> {}

