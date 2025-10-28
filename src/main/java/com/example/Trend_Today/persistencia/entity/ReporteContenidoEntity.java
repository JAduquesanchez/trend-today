package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "ReporteContenido")
@Getter
@Setter
@NoArgsConstructor
public class ReporteContenidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Long idReporte;

    private String motivo;
    private LocalDateTime fecha;
    private String texto;

    // --- Relaciones ---

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "id_contenido", referencedColumnName = "id_contenido")
    private ContenidoEntity contenido;
}