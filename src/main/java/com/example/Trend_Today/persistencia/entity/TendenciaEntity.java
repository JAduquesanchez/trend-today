package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Tendencia")
@Getter
@Setter
@NoArgsConstructor
public class TendenciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tendencia")
    private Long idTendencia;

    private String nombre;
    private LocalDateTime fecha;

    // --- Relaciones ---

    @OneToMany(mappedBy = "tendencia")
    private List<ContenidoEntity> contenidos;
}