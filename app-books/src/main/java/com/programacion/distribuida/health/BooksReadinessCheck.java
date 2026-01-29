package com.programacion.distribuida.health;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


  //Para verificar que el servicio está listo para recibir tráfico
  //Verifica la conexión con la base de datos

@Readiness
@ApplicationScoped
@SuppressWarnings("unused")
public class BooksReadinessCheck implements HealthCheck {

    private static final Logger LOG = LoggerFactory.getLogger(BooksReadinessCheck.class);

    @Inject
    EntityManager entityManager;

    @Override
    public HealthCheckResponse call() {
        try {
            // Intentar ejecutar una query simple para verificar la conexión BD
            entityManager.createNativeQuery("SELECT 1").getResultList();
            return HealthCheckResponse.up("Books Database");
        } catch (Exception e) {
            LOG.error("Books readiness check failed", e);
            return HealthCheckResponse.down("Books Database");
        }
    }
}

