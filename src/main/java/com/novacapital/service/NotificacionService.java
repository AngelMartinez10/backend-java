package com.novacapital.service;

import com.novacapital.dto.NotificacionResponse;
import com.novacapital.entity.Cliente;
import com.novacapital.entity.Notificacion;
import com.novacapital.exception.ResourceNotFoundException;
import com.novacapital.repository.NotificacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacionService {

    private final NotificacionRepository notificacionRepo;

    public NotificacionService(NotificacionRepository notificacionRepo) {
        this.notificacionRepo = notificacionRepo;
    }

    public List<NotificacionResponse> obtenerPorCliente(Integer idCliente) {
        return notificacionRepo.findByClienteIdClienteOrderByFechaDesc(idCliente)
                .stream().map(NotificacionResponse::from).collect(Collectors.toList());
    }

    public List<NotificacionResponse> obtenerNoLeidas(Integer idCliente) {
        return notificacionRepo.findByClienteIdClienteAndLeidoFalse(idCliente)
                .stream().map(NotificacionResponse::from).collect(Collectors.toList());
    }

    public long contarNoLeidas(Integer idCliente) {
        return notificacionRepo.countByClienteIdClienteAndLeidoFalse(idCliente);
    }

    @Transactional
    public void marcarTodasComoLeidas(Integer idCliente) {
        notificacionRepo.marcarTodasComoLeidas(idCliente);
    }

    @Transactional
    public void marcarComoLeida(Integer idNotificacion) {
        Notificacion n = notificacionRepo.findById(idNotificacion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Notificacion no encontrada: " + idNotificacion));
        n.setLeido(true);
        notificacionRepo.save(n);
    }

    @Transactional
    public void crearNotificacion(Cliente cliente, String mensaje) {
        notificacionRepo.save(new Notificacion(cliente, mensaje));
    }
}