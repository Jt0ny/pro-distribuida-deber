package com.programacion.distribuidarecommend.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Custom Health Indicator para verificar que el servicio está vivo
 */
@Component
@SuppressWarnings("unused")
public class RecommendLivenessHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        return Health.up()
                .withDetail("service", "Recommend API")
                .withDetail("status", "alive")
                .build();
    }
}

