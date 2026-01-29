package com.programacion.distribuida.health;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.HealthCheckResponseBuilder;
import org.eclipse.microprofile.health.Readiness;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicInteger;

//Métricas  para Prometheus
//Verifica la conexión a la base de datos y registra métricas

@Readiness
@ApplicationScoped
@SuppressWarnings("unused")
public class MetricsHealthCheck implements HealthCheck {

    private static final Logger LOG = LoggerFactory.getLogger(MetricsHealthCheck.class);

    @Inject
    MeterRegistry meterRegistry;

    @Inject
    EntityManager entityManager;

    private final AtomicInteger dbConnectionAttempts = new AtomicInteger(0);
    private final AtomicInteger dbConnectionFailures = new AtomicInteger(0);

    @PostConstruct
    void init() {
        // Registrar métricas en Prometheus
        meterRegistry.gauge("books.db.connection.attempts", dbConnectionAttempts);
        meterRegistry.gauge("books.db.connection.failures", dbConnectionFailures);
        LOG.info("Metrics Health Check initialized - Metrics registered in Prometheus");
    }

    @Override
    public HealthCheckResponse call() {
        dbConnectionAttempts.incrementAndGet();

        try {
            // Verificar conexión a la base de datos
            entityManager.createNativeQuery("SELECT 1").getResultList();

            HealthCheckResponseBuilder builder = HealthCheckResponse.named("Database with Metrics");
            builder.up();
            builder.withData("total_attempts", dbConnectionAttempts.get());
            builder.withData("total_failures", dbConnectionFailures.get());
            return builder.build();
        } catch (Exception e) {
            dbConnectionFailures.incrementAndGet();
            LOG.error("Database health check with metrics failed", e);

            HealthCheckResponseBuilder builder = HealthCheckResponse.named("Database with Metrics");
            builder.down();
            builder.withData("total_attempts", dbConnectionAttempts.get());
            builder.withData("total_failures", dbConnectionFailures.get());
            builder.withData("error", e.getMessage());
            return builder.build();
        }
    }
}

