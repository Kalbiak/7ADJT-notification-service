package br.com.hackathon.notificationservice.adapters.in.web.dto;

import br.com.hackathon.notificationservice.domain.Channel;
import br.com.hackathon.notificationservice.domain.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ManualNotificationRequest(
        @NotBlank String cpf,
        @NotNull NotificationType type,
        @NotBlank String title,
        @NotBlank String message,
        @NotNull Channel channel
) {
}
