package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "TipoUsuario")
@Getter
@Setter
@NoArgsConstructor
public class TipoUsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo")
    private Long idTipo;

    private String tipo;

    // --- Relaciones ---

    @OneToMany(mappedBy = "tipoUsuario")
    private List<UsuarioEntity> usuarios;
}
