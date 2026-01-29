package com.programacion.distribuida.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

//Para verificar que el servicio está vivo

//http://localhost:8060/actuator/health

@Component
@SuppressWarnings("unused")
public class CustomersLivenessHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        return Health.up()
                .withDetail("service", "Customers API")
                .withDetail("status", "alive")
                .build();
    }
}

