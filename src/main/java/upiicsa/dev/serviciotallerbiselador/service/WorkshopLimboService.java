package upiicsa.dev.serviciotallerbiselador.service;

import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;

import java.util.List;

public interface WorkshopLimboService {

    /**
     * Obtiene todas las órdenes pendientes (Estado_Taller = "PENDIENTE")
     */
    List<OrdenTrabajoResponseDTO> obtenerOrdenesPendientes();

    /**
     * Técnico toma una orden disponible
     * - Asigna ID_Tecnico
     * - Cambia Estado_Taller a "EN_PRODUCCION"
     */
    MensajeResponseDTO tomarOrden(Integer idOrden);

    /**
     * Obtiene las órdenes asignadas al técnico actual en producción
     */
    List<OrdenTrabajoResponseDTO> obtenerMisOrdenes();

    /**
     * Técnico finaliza una orden
     * - Cambia Estado_Taller a "TERMINADO"
     * - Registra fecha de término
     * - Notifica a LIMBO
     */
    MensajeResponseDTO terminarOrden(Integer idOrden);

    /**
     * Obtiene órdenes ya terminadas (para LIMBO)
     */
    List<OrdenTrabajoResponseDTO> obtenerOrdenesTerminadas();
}
