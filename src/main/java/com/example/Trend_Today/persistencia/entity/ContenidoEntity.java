package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table  (name = "Contenido")
@Getter
@Setter
@NoArgsConstructor

public class ContenidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String url;
    private LocalDateTime fechaPublicacion;
    @OneToMany(mappedBy = "id_contenido")
    private List<ContenidoListaEntity> contenido;

}
