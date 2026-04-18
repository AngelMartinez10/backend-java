package com.novacapital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad Puntuacion — valoración de un proyecto por un cliente.
 * Un cliente solo puede valorar un proyecto una vez (UNIQUE en BD).
 */
@Entity
@Table(name = "Puntuacion",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_cliente", "id_proyecto"}))
@Data
@NoArgsConstructor
public class Puntuacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_puntuacion")
    private Integer idPuntuacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proyecto", nullable = false)
    private Proyecto proyecto;

    @Column(nullable = false)
    private Integer valor; // 1-5

    @Column(columnDefinition = "TEXT")
    private String comentario;

    @Column(name = "fecha", updatable = false)
    private LocalDateTime fecha;

    @PrePersist
    protected void onCreate() {
        fecha = LocalDateTime.now();
    }
}