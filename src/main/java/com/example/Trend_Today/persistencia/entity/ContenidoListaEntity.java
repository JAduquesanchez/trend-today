package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ContenidoLista")
@Setter
@Getter
@NoArgsConstructor
public class ContenidoListaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ListaReproduccionEntity id_lista;

    @ManyToOne
    @JoinColumn(name = "id_contenido,,")
    private ContenidoEntity id_contenido;
}
