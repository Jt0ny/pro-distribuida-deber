package com.programacion.distribuida.health;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

//para verificar la conectividad con la BD

@Component("databaseHealth")
@SuppressWarnings("unused")
public class CustomersReadinessHealthIndicator implements HealthIndicator {

    private static final Logger LOG = LoggerFactory.getLogger(CustomersReadinessHealthIndicator.class);

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public CustomersReadinessHealthIndicator(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Health health() {
        try {
            // Verificar conexión a la base de datos
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);

            return Health.up()
                    .withDetail("database", "PostgreSQL")
                    .withDetail("status", "connected")
                    .build();
        } catch (Exception e) {
            LOG.error("Database readiness check failed", e);

            return Health.down()
                    .withDetail("database", "PostgreSQL")
                    .withDetail("status", "disconnected")
                    .withException(e)
                    .build();
        }
    }
}

