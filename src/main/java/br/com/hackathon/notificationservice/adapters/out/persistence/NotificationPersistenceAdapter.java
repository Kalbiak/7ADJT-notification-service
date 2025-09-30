package br.com.hackathon.notificationservice.adapters.out.persistence;

import br.com.hackathon.notificationservice.adapters.out.persistence.entity.NotificationEntity;
import br.com.hackathon.notificationservice.adapters.out.persistence.repo.SpringDataNotificationRepository;
import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.domain.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class NotificationPersistenceAdapter implements NotificationRepository {

    private final SpringDataNotificationRepository jpa;

    @Override
    public Notification save(Notification n) {
        var e = NotificationEntity.builder()
                .id(n.getId()).cpf(n.getCpf()).type(n.getType())
                .title(n.getTitle()).message(n.getMessage()).channel(n.getChannel())
                .createdAt(n.getCreatedAt()).delivered(n.isDelivered()).build();
        var s = jpa.save(e);
        return Notification.builder()
                .id(s.getId()).cpf(s.getCpf()).type(s.getType())
                .title(s.getTitle()).message(s.getMessage()).channel(s.getChannel())
                .createdAt(s.getCreatedAt()).delivered(s.isDelivered()).build();
    }

    @Override
    public List<Notification> findByCpfOrderByCreatedAtDesc(String cpf) {
        return jpa.findByCpfOrderByCreatedAtDesc(cpf).stream()
                .map(s -> Notification.builder()
                        .id(s.getId()).cpf(s.getCpf()).type(s.getType())
                        .title(s.getTitle()).message(s.getMessage()).channel(s.getChannel())
                        .createdAt(s.getCreatedAt()).delivered(s.isDelivered()).build())
                .toList();
    }
}
