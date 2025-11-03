package com.example.Trend_Today.persistencia.repository;

import com.example.Trend_Today.persistencia.entity.NotificacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacionRepository extends JpaRepository<NotificacionEntity, Long> {}

