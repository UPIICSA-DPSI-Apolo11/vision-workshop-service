package upiicsa.dev.serviciotallerbiselador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciotallerbiselador.entity.Inventario;

import java.util.Optional;

@Repository
public interface InventarioRepository
        extends JpaRepository<Inventario, Integer> {

    Optional<Inventario> findByIdProducto(Integer idProducto);

}