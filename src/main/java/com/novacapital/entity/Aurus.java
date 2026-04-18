package com.novacapital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Entidad Aurus — saldo de moneda virtual del cliente.
 * Relación 1:1 con Cliente.
 */
@Entity
@Table(name = "Aurus")
@Data
@NoArgsConstructor
public class Aurus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aurus")
    private Integer idAurus;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false, unique = true)
    private Cliente cliente;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal saldo = new BigDecimal("1000.00");

    public Aurus(Cliente cliente) {
        this.cliente = cliente;
        this.saldo = new BigDecimal("1000.00");
    }
}