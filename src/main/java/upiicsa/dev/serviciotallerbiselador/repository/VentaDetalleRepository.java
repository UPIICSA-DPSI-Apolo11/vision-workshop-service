package upiicsa.dev.serviciotallerbiselador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciotallerbiselador.entity.VentaDetalle;

import java.util.List;

@Repository
public interface VentaDetalleRepository
        extends JpaRepository<VentaDetalle, Integer> {

    List<VentaDetalle> findByIdVenta(Integer idVenta);

}