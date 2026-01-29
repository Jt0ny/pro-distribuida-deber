package com.programacion.distribuida.health;

import com.programacion.distribuida.clients.AuthorRestClient;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


 //Para verificar conectividad con APIs externas
 //Verifica la disponibilidad del servicio de Authors

@Readiness
@ApplicationScoped
@SuppressWarnings("unused")
public class ExternalAPIHealthCheck implements HealthCheck {

    private static final Logger LOG = LoggerFactory.getLogger(ExternalAPIHealthCheck.class);

    @RestClient
    AuthorRestClient authorsClient;

    @Override
    public HealthCheckResponse call() {
        try {
            // Verificar conectividad con el servicio de authors
            // Usamos un ISBN de prueba para verificar la conexión
            authorsClient.findByBook("test-health-check");
            return HealthCheckResponse.up("Authors API");
        } catch (Exception e) {
            LOG.error("Authors API health check failed", e);
            return HealthCheckResponse.down("Authors API");
        }
    }
}

