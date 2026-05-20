package upiicsa.dev.serviciotallerbiselador.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciotallerbiselador.dto.IniciarFabricacionRequestDTO;
import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.RegistrarMermaRequestDTO;
import upiicsa.dev.serviciotallerbiselador.entity.Inventario;
import upiicsa.dev.serviciotallerbiselador.entity.MovimientoInventario;
import upiicsa.dev.serviciotallerbiselador.entity.OrdenTrabajo;
import upiicsa.dev.serviciotallerbiselador.entity.VentaDetalle;
import upiicsa.dev.serviciotallerbiselador.exception.ResourceNotFoundException;
import upiicsa.dev.serviciotallerbiselador.repository.InventarioRepository;
import upiicsa.dev.serviciotallerbiselador.repository.MovimientoInventarioRepository;
import upiicsa.dev.serviciotallerbiselador.repository.OrdenTrabajoRepository;
import upiicsa.dev.serviciotallerbiselador.repository.VentaDetalleRepository;
import upiicsa.dev.serviciotallerbiselador.service.TallerBiseladorService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TallerBiseladorServiceImpl implements TallerBiseladorService {

    private final OrdenTrabajoRepository ordenTrabajoRepository;
    private final InventarioRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final VentaDetalleRepository ventaDetalleRepository;

    @Override
    public List<OrdenTrabajoResponseDTO> obtenerOrdenesTrabajo() {

        List<OrdenTrabajo> ordenes =
                ordenTrabajoRepository.findByEstadoTaller("PENDIENTE");

        return ordenes.stream().map(this::mapToDTO).toList();
    }

    @Override
    public OrdenTrabajoResponseDTO obtenerOrdenPorId(Integer idOrden) {

        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));

        return mapToDTO(orden);
    }

    @Override
    public MensajeResponseDTO iniciarFabricacion(
            Integer idOrden,
            IniciarFabricacionRequestDTO request) {

        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));

        orden.setEstadoTaller("EN_PROCESO");
        orden.setIdTecnico(request.getIdTecnico());
        orden.setFechaInicio(LocalDateTime.now());

        ordenTrabajoRepository.save(orden);

        return new MensajeResponseDTO(
                "Fabricación iniciada correctamente");
    }

    @Override
    public MensajeResponseDTO registrarMerma(
            Integer idOrden,
            RegistrarMermaRequestDTO request) {

        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));

        List<VentaDetalle> detalles =
                ventaDetalleRepository.findByIdVenta(
                        orden.getIdVenta());

        for (VentaDetalle detalle : detalles) {

            Inventario inventario =
                    inventarioRepository.findByIdProducto(
                                    detalle.getIdProducto())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Inventario no encontrado"));

            inventario.setStockActual(
                    inventario.getStockActual()
                            - detalle.getCantidad());

            inventarioRepository.save(inventario);

            MovimientoInventario movimiento =
                    new MovimientoInventario();

            movimiento.setIdInventario(
                    inventario.getIdInventario());

            movimiento.setIdSujeto(
                    request.getIdTecnico());

            movimiento.setTipoMovimiento("MERMA");

            movimiento.setCantidad(
                    detalle.getCantidad());

            movimiento.setMotivo(
                    "Merma por fabricación");

            movimiento.setReferenciaExterna(
                    String.valueOf(idOrden));

            movimientoInventarioRepository.save(movimiento);
        }

        return new MensajeResponseDTO(
                "Merma registrada correctamente");
    }

    @Override
    public MensajeResponseDTO completarOrden(Integer idOrden) {

        OrdenTrabajo orden = ordenTrabajoRepository.findById(idOrden)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Orden de trabajo no encontrada"));

        orden.setEstadoTaller("COMPLETADO");
        orden.setFechaTermino(LocalDateTime.now());

        ordenTrabajoRepository.save(orden);

        return new MensajeResponseDTO(
                "Orden completada correctamente");
    }

    private OrdenTrabajoResponseDTO mapToDTO(OrdenTrabajo orden) {

        OrdenTrabajoResponseDTO dto =
                new OrdenTrabajoResponseDTO();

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