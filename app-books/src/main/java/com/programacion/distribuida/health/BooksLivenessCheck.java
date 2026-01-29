package com.programacion.distribuida.health;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;


// Para verificar que el servicio está vivo

//http://localhost:8090/q/health
@Liveness
@ApplicationScoped
@SuppressWarnings("unused")
public class BooksLivenessCheck implements HealthCheck {

    @Override
    public HealthCheckResponse call() {
        return HealthCheckResponse.up("Books Liveness");
    }
}

