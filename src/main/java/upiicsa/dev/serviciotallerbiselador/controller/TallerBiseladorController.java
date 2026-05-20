package upiicsa.dev.serviciotallerbiselador.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciotallerbiselador.dto.IniciarFabricacionRequestDTO;
import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.RegistrarMermaRequestDTO;
import upiicsa.dev.serviciotallerbiselador.service.TallerBiseladorService;

import java.util.List;

@RestController
@RequestMapping("/api/taller/ordenes")
@RequiredArgsConstructor
public class TallerBiseladorController {

    private final TallerBiseladorService tallerBiseladorService;

    @GetMapping
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerOrdenesTrabajo() {
        return ResponseEntity.ok(tallerBiseladorService.obtenerOrdenesTrabajo());
    }

    @GetMapping("/{idOrden}")
    public ResponseEntity<OrdenTrabajoResponseDTO> obtenerOrdenPorId(
            @PathVariable Integer idOrden) {
        return ResponseEntity.ok(tallerBiseladorService.obtenerOrdenPorId(idOrden));
    }

    @PutMapping("/{idOrden}/iniciar-fabricacion")
    public ResponseEntity<MensajeResponseDTO> iniciarFabricacion(
            @PathVariable Integer idOrden,
            @RequestBody IniciarFabricacionRequestDTO request) {
        return ResponseEntity.ok(tallerBiseladorService.iniciarFabricacion(idOrden, request));
    }

    @PostMapping("/{idOrden}/registrar-merma")
    public ResponseEntity<MensajeResponseDTO> registrarMerma(
            @PathVariable Integer idOrden,
            @RequestBody RegistrarMermaRequestDTO request) {
        return ResponseEntity.ok(tallerBiseladorService.registrarMerma(idOrden, request));
    }

    @PutMapping("/{idOrden}/completar")
    public ResponseEntity<MensajeResponseDTO> completarOrden(
            @PathVariable Integer idOrden) {
        return ResponseEntity.ok(tallerBiseladorService.completarOrden(idOrden));
    }
}