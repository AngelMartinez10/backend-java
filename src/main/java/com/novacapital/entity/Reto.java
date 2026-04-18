package com.novacapital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entidad Reto — logros disponibles en la aplicación.
 */
@Entity
@Table(name = "Reto")
@Data
@NoArgsConstructor
public class Reto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reto")
    private Integer idReto;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal recompensa;

    @Column(nullable = false)
    private Boolean activo = true;

    @OneToMany(mappedBy = "reto", fetch = FetchType.LAZY)
    private List<ClienteReto> clienteRetos;
}