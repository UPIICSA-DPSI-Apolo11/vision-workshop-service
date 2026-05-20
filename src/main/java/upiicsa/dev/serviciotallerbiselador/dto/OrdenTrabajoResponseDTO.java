package upiicsa.dev.serviciotallerbiselador.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrdenTrabajoResponseDTO {

    private Integer idOrden;
    private Integer idVenta;
    private Integer idExamen;
    private Integer idTecnico;

    private String estadoTaller;

    private Integer prioridad;

    private LocalDateTime fechaInicio;
    private LocalDateTime fechaTermino;
    private LocalDateTime fechaEntrega;

    private String comentarios;
}