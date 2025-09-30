package br.com.hackathon.notificationservice.application.port.in;

import br.com.hackathon.notificationservice.domain.Channel;
import br.com.hackathon.notificationservice.domain.NotificationType;

public interface SendManualNotificationUseCase {
    void send(String cpf, NotificationType type, String title, String message, Channel channel);
}
