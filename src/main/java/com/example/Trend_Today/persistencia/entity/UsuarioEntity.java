package com.example.Trend_Today.persistencia.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Usuario")
@Getter
@Setter
@NoArgsConstructor
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    private String nombre;
    private String email;
    private String password; // En un proyecto real, esto debería estar hasheado

    // --- Relaciones ---

    @ManyToOne
    @JoinColumn(name = "id_tipo_usuario", referencedColumnName = "id_tipo")
    private TipoUsuarioEntity tipoUsuario;

    @OneToOne
    @JoinColumn(name = "id_perfil", referencedColumnName = "id_perfil")
    private PerfilUsuarioEntity perfil;

    @OneToMany(mappedBy = "usuario")
    private List<InteraccionUsuarioEntity> interacciones;

    @OneToMany(mappedBy = "usuario")
    private List<NotificacionEntity> notificaciones;

    @OneToMany(mappedBy = "usuario")
    private List<ListaReproduccionEntity> listasReproduccion;

    @OneToMany(mappedBy = "usuario")
    private List<ComentarioEntity> comentarios;

    @OneToMany(mappedBy = "usuario")
    private List<HistorialVisualizacionEntity> historial;

    @OneToMany(mappedBy = "usuario")
    private List<ReporteContenidoEntity> reportes;
}