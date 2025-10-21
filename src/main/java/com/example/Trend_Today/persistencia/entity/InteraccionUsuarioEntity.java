package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "interaccionUsuario")
@Setter
@Getter
@NoArgsConstructor

public class InteraccionUsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UsuarioEntity id_usuario;

    @ManyToOne
    private ContenidoEntity id_contenido;

    private String tipoInteraccion;
}

