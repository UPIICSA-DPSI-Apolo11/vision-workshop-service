package upiicsa.dev.serviciotallerbiselador.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciotallerbiselador.client.LimboClient;
import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciotallerbiselador.entity.OrdenTrabajo;
import upiicsa.dev.serviciotallerbiselador.exception.ResourceNotFoundException;
import upiicsa.dev.serviciotallerbiselador.repository.OrdenTrabajoRepository;
import upiicsa.dev.serviciotallerbiselador.service.WorkshopLimboService;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class WorkshopLimboServiceImpl implements WorkshopLimboService {

    private final OrdenTrabajoRepository ordenTrabajoRepository;
    private final LimboClient limboClient;

    @Override
    @Transactional(readOnly = true)
    public List<OrdenTrabajoResponseDTO> obtenerOrdenesPendientes() {
        log.info("Obteniendo órdenes pendientes");
        
        List<OrdenTrabajo> ordenes = ordenTrabajoRepository
                .findByEstadoTaller("PENDIENTE");
        
        return ordenes.stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public MensajeResponseDTO tomarOrden(Integer idOrden) {
        log.info("Técnico tomando orden: {}", idOrden);
        
        Integer idTecnico = obtenerIdTecnicoActual();
        
        // Validar que la orden existe
        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() -> 
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));
        
        // Validar que está en estado PENDIENTE
        if (!orden.getEstadoTaller().equals("PENDIENTE")) {
            throw new IllegalStateException(
                    "La orden no está en estado PENDIENTE");
        }
        
        // Asignar técnico y cambiar estado
        orden.setIdTecnico(idTecnico);
        orden.setEstadoTaller("EN_PRODUCCION");
        orden.setFechaInicio(LocalDateTime.now());
        orden.setCreadoPor("TECNICO_" + idTecnico);
        
        ordenTrabajoRepository.save(orden);
        
        log.info("Orden {} asignada al técnico {}", idOrden, idTecnico);
        
        return new MensajeResponseDTO(
                "Orden " + idOrden + " asignada correctamente al técnico " + idTecnico);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdenTrabajoResponseDTO> obtenerMisOrdenes() {
        log.info("Obteniendo órdenes del técnico actual");
        
        Integer idTecnico = obtenerIdTecnicoActual();
        
        List<OrdenTrabajo> ordenes = ordenTrabajoRepository
                .findByIdTecnicoAndEstadoTaller(idTecnico, "EN_PRODUCCION");
        
        return ordenes.stream()
                .map(this::mapToDTO)
                .toList();
    }

    @Override
    public MensajeResponseDTO terminarOrden(Integer idOrden) {
        log.info("Técnico terminando orden: {}", idOrden);
        
        Integer idTecnico = obtenerIdTecnicoActual();
        
        // Validar que la orden existe
        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() -> 
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));
        
        // Validar que está en estado EN_PRODUCCION
        if (!orden.getEstadoTaller().equals("EN_PRODUCCION")) {
            throw new IllegalStateException(
                    "La orden no está en estado EN_PRODUCCION");
        }
        
        // Validar que el técnico que termina es el asignado
        if (!orden.getIdTecnico().equals(idTecnico)) {
            throw new IllegalStateException(
                    "Solo el técnico asignado puede terminar esta orden");
        }
        
        // Actualizar orden
        LocalDateTime ahora = LocalDateTime.now();
        orden.setEstadoTaller("TERMINADO");
        orden.setFechaTermino(ahora);
        
        ordenTrabajoRepository.save(orden);
        
        // Notificar a LIMBO
        limboClient.notificarOrdenTerminada(idOrden, ahora, idTecnico);
        
        log.info("Orden {} terminada por técnico {} y notificado a LIMBO", 
                idOrden, idTecnico);
        
        return new MensajeResponseDTO(
                "Orden " + idOrden + " completada y notificada a LIMBO");
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdenTrabajoResponseDTO> obtenerOrdenesTerminadas() {
        log.info("Obteniendo órdenes terminadas (para LIMBO)");
        
        List<OrdenTrabajo> ordenes = ordenTrabajoRepository
                .findByEstadoTaller("TERMINADO");
        
        return ordenes.stream()
                .map(this::mapToDTO)
                .toList();
    }

    /**
     * Obtiene el ID del técnico actual desde el contexto de seguridad
     */
    private Integer obtenerIdTecnicoActual() {
        Authentication authentication = 
                SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException(
                    "No hay técnico autenticado");
        }
        
        // El nombre de usuario es el ID del técnico
        String idTecnicoStr = authentication.getName();
        try {
            return Integer.parseInt(idTecnicoStr);
        } catch (NumberFormatException e) {
            throw new IllegalStateException(
                    "El ID del técnico debe ser un número");
        }
    }

    /**
     * Mapea OrdenTrabajo a OrdenTrabajoResponseDTO
     */
    private OrdenTrabajoResponseDTO mapToDTO(OrdenTrabajo orden) {
        OrdenTrabajoResponseDTO dto = new OrdenTrabajoResponseDTO();
        
        dto.setIdOrden(orden.getIdOrden());
        dto.setIdVenta(orden.getIdVenta());
        dto.setIdExamen(orden.getIdExamen());
        dto.setIdTecnico(orden.getIdTecnico());
        dto.setEstadoTaller(orden.getEstadoTaller());
        dto.setPrioridad(orden.getPrioridad());
        dto.setFechaInicio(orden.getFechaInicio());
        dto.setFechaTermino(orden.getFechaTermino());
        dto.setFechaEntrega(orden.getFechaEntrega());
        dto.setComentarios(orden.getComentarios());
        
        return dto;
    }
}
