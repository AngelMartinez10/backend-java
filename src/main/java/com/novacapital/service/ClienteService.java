package com.novacapital.service;

import com.novacapital.dto.ClienteResponse;
import com.novacapital.entity.Aurus;
import com.novacapital.entity.Cliente;
import com.novacapital.exception.ResourceNotFoundException;
import com.novacapital.repository.AurusRepository;
import com.novacapital.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * Servicio de gestión de clientes.
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepo;
    private final AurusRepository aurusRepo;

    public ClienteService(ClienteRepository clienteRepo, AurusRepository aurusRepo) {
        this.clienteRepo = clienteRepo;
        this.aurusRepo   = aurusRepo;
    }

    /**
     * Obtiene el perfil completo de un cliente.
     */
    public ClienteResponse obtenerPerfil(Integer idCliente) {
        Cliente cliente = clienteRepo.findById(idCliente)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + idCliente));

        BigDecimal saldo = aurusRepo.findByClienteIdCliente(idCliente)
                .map(Aurus::getSaldo)
                .orElse(BigDecimal.ZERO);

        return ClienteResponse.from(cliente, saldo);
    }

    /**
     * Obtiene el cliente por email (usado internamente).
     */
    public Cliente obtenerPorEmail(String email) {
        return clienteRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado: " + email));
    }

    /**
     * Devuelve el saldo Aurus de un cliente.
     */
    public BigDecimal obtenerSaldo(Integer idCliente) {
        return aurusRepo.findByClienteIdCliente(idCliente)
                .map(Aurus::getSaldo)
                .orElse(BigDecimal.ZERO);
    }
}