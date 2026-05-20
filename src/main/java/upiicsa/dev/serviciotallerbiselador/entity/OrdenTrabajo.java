package upiicsa.dev.serviciotallerbiselador.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Orden_Trabajo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrdenTrabajo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Orden")
    private Integer idOrden;

    @Column(name = "ID_Venta", nullable = false)
    private Integer idVenta;

    @Column(name = "ID_Examen", nullable = false)
    private Integer idExamen;

    @Column(name = "ID_Tecnico")
    private Integer idTecnico;

    @Column(name = "Estado_Taller")
    private String estadoTaller;

    @Column(name = "Prioridad")
    private Integer prioridad;

    @Column(name = "Fecha_Inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "Fecha_Termino")
    private LocalDateTime fechaTermino;

    @Column(name = "Fecha_Entrega")
    private LocalDateTime fechaEntrega;

    @Column(name = "Comentarios")
    private String comentarios;

    @Column(name = "Creado_Por")
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;
}