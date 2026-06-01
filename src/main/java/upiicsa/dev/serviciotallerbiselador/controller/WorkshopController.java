package upiicsa.dev.serviciotallerbiselador.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciotallerbiselador.service.WorkshopLimboService;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WorkshopController {

    private final WorkshopLimboService workshopLimboService;

    /**
     * GET /api/ordenes-pendientes
     * Devuelve: Lista de Orden_Trabajo con Estado_Taller = "PENDIENTE"
     */
    @GetMapping("/ordenes-pendientes")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerOrdenesPendientes() {
        return ResponseEntity.ok(
                workshopLimboService.obtenerOrdenesPendientes()
        );
    }

    /**
     * POST /api/tomar-orden/{id_orden}
     * Acción: Técnico toma la orden
     * - Asigna: Orden_Trabajo.ID_Tecnico = técnico_actual
     * - Cambia: Estado_Taller = "EN_PRODUCCION"
     * - Registra en Historial_Asignaciones
     */
    @PostMapping("/tomar-orden/{id_orden}")
    public ResponseEntity<MensajeResponseDTO> tomarOrden(
            @PathVariable("id_orden") Integer idOrden) {
        return ResponseEntity.ok(
                workshopLimboService.tomarOrden(idOrden)
        );
    }

    /**
     * GET /api/mis-ordenes
     * Devuelve: Ordenes donde ID_Tecnico = técnico_actual y
     *           Estado_Taller = "EN_PRODUCCION"
     */
    @GetMapping("/mis-ordenes")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerMisOrdenes() {
        return ResponseEntity.ok(
                workshopLimboService.obtenerMisOrdenes()
        );
    }

    /**
     * PUT /api/terminar-orden/{id_orden}
     * Acción: Técnico termina la orden
     * - Cambia: Estado_Taller = "TERMINADO"
     * - Fecha_Termino = NOW()
     * - Registra en Historial_Asignaciones
     * - Notifica a LIMBO (llamar LimboClient.notificarOrdenTerminada)
     */
    @PutMapping("/terminar-orden/{id_orden}")
    public ResponseEntity<MensajeResponseDTO> terminarOrden(
            @PathVariable("id_orden") Integer idOrden) {
        return ResponseEntity.ok(
                workshopLimboService.terminarOrden(idOrden)
        );
    }

    /**
     * GET /api/ordenes-terminadas
     * SOLO para LIMBO: Devuelve órdenes con Estado = "TERMINADO"
     */
    @GetMapping("/ordenes-terminadas")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerOrdenesTerminadas() {
        return ResponseEntity.ok(
                workshopLimboService.obtenerOrdenesTerminadas()
        );
    }
}
