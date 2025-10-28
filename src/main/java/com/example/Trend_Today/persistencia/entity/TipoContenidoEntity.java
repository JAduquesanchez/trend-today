package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "TipoContenido")
@Getter
@Setter
@NoArgsConstructor
public class TipoContenidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_contenido")
    private Long idTipoContenido;

    private String tipo;

    // --- Relaciones ---

    @OneToMany(mappedBy = "tipoContenido")
    private List<ContenidoEntity> contenidos;
}