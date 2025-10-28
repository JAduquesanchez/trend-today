package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Fuente")
@Getter
@Setter
@NoArgsConstructor
public class FuenteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fuente")
    private Long idFuente;

    private String nombre;

    // --- Relaciones ---

    @OneToMany(mappedBy = "fuente")
    private List<ContenidoEntity> contenidos;
}