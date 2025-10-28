package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Comentario")
@Getter
@Setter
@NoArgsConstructor
public class ComentarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_comentario")
    private Long idComentario;

    private String texto;
    private LocalDateTime fecha; // El diagrama no lo muestra, pero es estándar

    // --- Relaciones ---

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_contenido", referencedColumnName = "id_contenido")
    private ContenidoEntity contenido;
}