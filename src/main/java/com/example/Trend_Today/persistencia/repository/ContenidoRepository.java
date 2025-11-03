package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.ContenidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContenidoRepository extends JpaRepository<ContenidoEntity, Long> {}

