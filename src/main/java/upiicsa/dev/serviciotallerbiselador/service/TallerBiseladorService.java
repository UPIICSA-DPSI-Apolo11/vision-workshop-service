package upiicsa.dev.serviciotallerbiselador.service;

import upiicsa.dev.serviciotallerbiselador.dto.IniciarFabricacionRequestDTO;
import upiicsa.dev.serviciotallerbiselador.dto.MensajeResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciotallerbiselador.dto.RegistrarMermaRequestDTO;

import java.util.List;

public interface TallerBiseladorService {

    List<OrdenTrabajoResponseDTO> obtenerOrdenesTrabajo();

    OrdenTrabajoResponseDTO obtenerOrdenPorId(Integer idOrden);

    MensajeResponseDTO iniciarFabricacion(
            Integer idOrden,
            IniciarFabricacionRequestDTO request
    );

    MensajeResponseDTO registrarMerma(
            Integer idOrden,
            RegistrarMermaRequestDTO request
    );

    MensajeResponseDTO completarOrden(Integer idOrden);

}