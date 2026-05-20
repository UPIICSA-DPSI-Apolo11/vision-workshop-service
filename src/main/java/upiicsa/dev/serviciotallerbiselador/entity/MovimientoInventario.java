package upiicsa.dev.serviciotallerbiselador.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Movimientos_Inventario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Movimiento")
    private Integer idMovimiento;

    @Column(name = "ID_Inventario", nullable = false)
    private Integer idInventario;

    @Column(name = "`ID_Sujeto`", nullable = false)
    private Integer idSujeto;

    @Column(name = "Tipo_Movimiento", nullable = false)
    private String tipoMovimiento;

    @Column(name = "Cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "Motivo")
    private String motivo;

    @Column(name = "Referencia_Externa")
    private String referenciaExterna;

    @Column(name = "Fecha_Movimiento")
    private LocalDateTime fechaMovimiento;
}