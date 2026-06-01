package upiicsa.dev.serviciotallerbiselador.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciotallerbiselador.entity.OrdenTrabajo;

import java.util.List;

@Repository
public interface OrdenTrabajoRepository
        extends JpaRepository<OrdenTrabajo, Integer> {

    List<OrdenTrabajo> findByEstadoTaller(String estadoTaller);

    List<OrdenTrabajo> findByIdTecnicoAndEstadoTaller(
            Integer idTecnico,
            String estadoTaller
    );
}