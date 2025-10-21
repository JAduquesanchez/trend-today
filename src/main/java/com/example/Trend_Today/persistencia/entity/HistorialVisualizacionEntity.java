package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "HistorialVisualizacion")
@Setter
@Getter
@NoArgsConstructor
public class HistorialVisualizacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UsuarioEntity usuario;

    @ManyToOne
    private ContenidoEntity contenido;

    private LocalDateTime fechaVisualizacion;
}

