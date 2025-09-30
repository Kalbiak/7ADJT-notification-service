package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.in.SendManualNotificationUseCase;
import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.application.port.out.NotificationSender;
import br.com.hackathon.notificationservice.application.port.out.UserDirectory;
import br.com.hackathon.notificationservice.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class SendManualNotificationUseCaseImpl implements SendManualNotificationUseCase {

    private final NotificationRepository repository;
    @Qualifier("pushSender")
    private final NotificationSender pushSender;

    @Qualifier("smsSender")
    private final NotificationSender smsSender;
    private final UserDirectory userDirectory;

    @Override
    public void send(String cpf, NotificationType type, String title, String message, Channel channel) {
        String destination = switch (channel) {
            case PUSH -> userDirectory.findPushTokenByCpf(cpf);
            case SMS -> userDirectory.findPhoneByCpf(cpf);
        };
        if (destination == null || destination.isBlank()) {
            throw new IllegalStateException("Destino não encontrado para o CPF.");
        }

        switch (channel) {
            case PUSH -> pushSender.send(destination, title, message);
            case SMS -> smsSender.send(destination, title, message);
        }

        repository.save(Notification.builder()
                .cpf(cpf).type(type).title(title).message(message).channel(channel)
                .createdAt(OffsetDateTime.now()).delivered(true).build());
    }
}
