package upiicsa.dev.serviciotallerbiselador.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Venta_Detalle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VentaDetalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_VentaDetalle")
    private Integer idVentaDetalle;

    @Column(name = "ID_Venta", nullable = false)
    private Integer idVenta;

    @Column(name = "ID_Producto", nullable = false)
    private Integer idProducto;

    @Column(name = "Cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "Precio_Unitario", nullable = false)
    private BigDecimal precioUnitario;

    @Column(name = "Subtotal", nullable = false)
    private BigDecimal subtotal;
}