package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {}

