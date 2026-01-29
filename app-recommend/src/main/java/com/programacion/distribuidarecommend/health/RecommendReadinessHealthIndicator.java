package com.programacion.distribuidarecommend.health;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;
import org.springframework.ai.chat.client.ChatClient;

/**
 * Custom Health Indicator para verificar la disponibilidad del OpenAI service
 */
@Component("openAIHealth")
@SuppressWarnings("unused")
public class RecommendReadinessHealthIndicator implements HealthIndicator {

    private static final Logger LOG = LoggerFactory.getLogger(RecommendReadinessHealthIndicator.class);

    private final ChatClient chatClient;

    @Autowired
    public RecommendReadinessHealthIndicator(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public Health health() {
        try {
            // Verificar que el servicio de OpenAI esté disponible
            // Hacemos una llamada simple para verificar conectividad
            String response = chatClient.prompt()
                    .user("health check")
                    .call()
                    .content();

            return Health.up()
                    .withDetail("service", "OpenAI API")
                    .withDetail("status", "connected")
                    .withDetail("response", response != null ? "OK" : "NO_RESPONSE")
                    .build();
        } catch (Exception e) {
            LOG.error("OpenAI API readiness check failed", e);

            return Health.down()
                    .withDetail("service", "OpenAI API")
                    .withDetail("status", "disconnected")
                    .withException(e)
                    .build();
        }
    }
}

