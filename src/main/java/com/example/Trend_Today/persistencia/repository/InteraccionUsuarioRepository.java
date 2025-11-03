package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.InteraccionUsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InteraccionUsuarioRepository extends JpaRepository<InteraccionUsuarioEntity, Long> {}