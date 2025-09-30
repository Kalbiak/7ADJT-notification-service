package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.in.SendQueueUpdateUseCase;
import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.application.port.out.NotificationSender;
import br.com.hackathon.notificationservice.application.port.out.UserDirectory;
import br.com.hackathon.notificationservice.domain.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendQueueUpdateUseCaseImpl implements SendQueueUpdateUseCase {

    private final NotificationRepository repository;
    @Qualifier("pushSender")
    private final NotificationSender pushSender;

    @Qualifier("smsSender")
    private final NotificationSender smsSender;
    private final UserDirectory userDirectory;

    @Override
    public void onQueueUpdated(QueueSnapshot snap, String correlationId) {
        // Regras:
        // - Se status = CALLED -> enviar chamada imediata (PUSH e SMS)
        // - Caso contrário -> enviar atualização da posição (somente PUSH)
        var title = switch (snap.status()) {
            case "CALLED" -> "Você foi chamado!";
            default -> "Atualização da sua fila";
        };

        var msgBase = "Risco: %s | Posição: %d | ETA: %d min"
                .formatted(snap.risk(), snap.position(), snap.etaMinutes());

        var pushToken = userDirectory.findPushTokenByCpf(snap.cpf());
        var phone = userDirectory.findPhoneByCpf(snap.cpf());

        // PUSH sempre
        var pushNtf = Notification.builder()
                .cpf(snap.cpf())
                .type(snap.status().equals("CALLED") ? NotificationType.CALL_FOR_ATTENDANCE : NotificationType.QUEUE_POSITION)
                .title(title)
                .message(msgBase)
                .channel(Channel.PUSH)
                .createdAt(OffsetDateTime.now())
                .delivered(true)
                .build();
        pushSender.send(pushToken, pushNtf.getTitle(), pushNtf.getMessage());
        repository.save(pushNtf);

        // SMS apenas quando chamado
        if ("CALLED".equals(snap.status())) {
            var smsNtf = Notification.builder()
                    .cpf(snap.cpf())
                    .type(NotificationType.CALL_FOR_ATTENDANCE)
                    .title("Chamada para atendimento")
                    .message("Dirija-se à sala indicada. " + msgBase)
                    .channel(Channel.SMS)
                    .createdAt(OffsetDateTime.now())
                    .delivered(true)
                    .build();
            smsSender.send(phone, smsNtf.getTitle(), smsNtf.getMessage());
            repository.save(smsNtf);
        }

        log.info("Notifications sent cpf={} status={} corr={}", snap.cpf(), snap.status(), correlationId);
    }
}
