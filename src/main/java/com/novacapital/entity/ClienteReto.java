package com.novacapital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entidad ClienteReto — relación N:M entre Cliente y Reto.
 * Usa clave compuesta (id_cliente, id_reto).
 */
@Entity
@Table(name = "Cliente_Reto")
@Data
@NoArgsConstructor
public class ClienteReto {

    @EmbeddedId
    private ClienteRetoId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idCliente")
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idReto")
    @JoinColumn(name = "id_reto")
    private Reto reto;

    @Column(nullable = false)
    private Boolean completado = false;

    @Column(name = "fecha_completado")
    private LocalDateTime fechaCompletado;

    // Clave primaria compuesta embebida
    @Embeddable
    @Data
    @NoArgsConstructor
    public static class ClienteRetoId implements Serializable {
        @Column(name = "id_cliente")
        private Integer idCliente;
        @Column(name = "id_reto")
        private Integer idReto;

        public ClienteRetoId(Integer idCliente, Integer idReto) {
            this.idCliente = idCliente;
            this.idReto = idReto;
        }
    }
}