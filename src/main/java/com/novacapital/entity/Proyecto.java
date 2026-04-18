package com.novacapital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidad Proyecto — proyecto de inversión creado por un cliente.
 */
@Entity
@Table(name = "Proyecto")
@Data
@NoArgsConstructor
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proyecto")
    private Integer idProyecto;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(length = 100)
    private String categoria;

    @Column(name = "objetivo_inversion", nullable = false, precision = 12, scale = 2)
    private BigDecimal objetivoInversion;

    @Column(name = "cantidad_actual", nullable = false, precision = 12, scale = 2)
    private BigDecimal cantidadActual = BigDecimal.ZERO;

    // Columna generada en BD: la leemos pero no la escribimos desde Java
    @Column(name = "porcentaje", insertable = false, updatable = false, precision = 5, scale = 2)
    private BigDecimal porcentaje;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoProyecto estado = EstadoProyecto.ACTIVO;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    // FK creador
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY)
    private List<Inversion> inversiones;

    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY)
    private List<Puntuacion> puntuaciones;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    // Enum de estados
    public enum EstadoProyecto {
        ACTIVO, EN_PROGRESO, FINANCIADO, CANCELADO
    }
}