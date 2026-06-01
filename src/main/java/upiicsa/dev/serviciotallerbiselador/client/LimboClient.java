package upiicsa.dev.serviciotallerbiselador.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Cliente para comunicarse con LIMBO
 * Base URL: http://localhost:8080/api
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LimboClient {

    private final RestTemplate restTemplate;

    @Value("${limbo.url}")
    private String limboUrl;

    /**
     * Notifica a LIMBO que una orden ha sido completada
     * 
     * @param idOrden ID de la orden completada
     * @param fechaTermino Fecha de término de la orden
     * @param idTecnico ID del técnico que terminó la orden
     */
    public void notificarOrdenTerminada(Integer idOrden, LocalDateTime fechaTermino, Integer idTecnico) {
        try {
            String url = limboUrl + "/ordenes-terminadas/" + idOrden;
            
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("idOrden", idOrden);
            requestBody.put("estadoTaller", "TERMINADO");
            requestBody.put("fechaTermino", fechaTermino);
            requestBody.put("idTecnico", idTecnico);
            
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody);
            
            restTemplate.exchange(url, HttpMethod.PUT, request, String.class);
            
            log.info("Orden {} notificada a LIMBO como TERMINADA", idOrden);
        } catch (Exception e) {
            log.error("Error al notificar orden {} a LIMBO: {}", idOrden, e.getMessage());
            throw new RuntimeException("Error al notificar a LIMBO: " + e.getMessage());
        }
    }
}
