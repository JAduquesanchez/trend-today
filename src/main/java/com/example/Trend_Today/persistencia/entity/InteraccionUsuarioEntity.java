package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "InteraccionUsuario")
@Getter
@Setter
@NoArgsConstructor
public class InteraccionUsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_interaccion")
    private Long idInteraccion;

    private LocalDateTime fecha;

    @Column(name = "tipo_interaccion")
    private String tipoInteraccion; // Podrías usar un Enum

    // --- Relaciones ---

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario")
    private UsuarioEntity usuario;

    // El diagrama es ambiguo, pero parece que también se relaciona con PerfilUsuario
    // Si es así, descomenta esto. Si no, bórralo.
    @ManyToOne
     @JoinColumn(name = "id_perfil", referencedColumnName = "id_perfil")
     private PerfilUsuarioEntity perfil;
}

