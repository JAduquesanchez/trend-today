package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "Contenido")
@Getter
@Setter
@NoArgsConstructor
public class ContenidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contenido")
    private Long idContenido;

    // Campos supuestos (no visibles en el diagrama)
    private String titulo;
    private String url;
    private LocalDateTime fechaPublicacion;

    // --- Relaciones ---

    @ManyToOne
    @JoinColumn(name = "id_categoria", referencedColumnName = "id_categoria")
    private CategoriaEntity categoria;

    @ManyToOne
    @JoinColumn(name = "id_tipo_contenido", referencedColumnName = "id_tipo_contenido")
    private TipoContenidoEntity tipoContenido;

    @ManyToOne
    @JoinColumn(name = "id_fuente", referencedColumnName = "id_fuente")
    private FuenteEntity fuente;

    @ManyToOne
    @JoinColumn(name = "id_tendencia", referencedColumnName = "id_tendencia")
    private TendenciaEntity tendencia;

    @OneToMany(mappedBy = "contenido")
    private List<ComentarioEntity> comentarios;

    @OneToMany(mappedBy = "contenido")
    private List<HistorialVisualizacionEntity> visualizaciones;

    @OneToMany(mappedBy = "contenido")
    private List<ReporteContenidoEntity> reportes;

    @ManyToMany(mappedBy = "contenidos")
    private Set<ListaReproduccionEntity> listasReproduccion;
}