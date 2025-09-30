package br.com.hackathon.notificationservice.adapters.out.messaging;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "hackathon.messaging")
public record RabbitProps(
        String exchange,
        String rkQueueUpdated,
        String queueQueueUpdated
) {
}
