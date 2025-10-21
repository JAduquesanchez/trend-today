package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Reportecontenido")
@Setter
@Getter
@NoArgsConstructor
public class ReporteContenidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UsuarioEntity id_usuario;

    @ManyToOne
    private ContenidoEntity id_contenido;

    private String motivo;

    private LocalDateTime fecha;
}
