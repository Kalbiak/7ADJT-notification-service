package br.com.hackathon.notificationservice.application.port.out;

import br.com.hackathon.notificationservice.domain.Notification;

import java.util.List;

public interface NotificationRepository {
    Notification save(Notification n);

    List<Notification> findByCpfOrderByCreatedAtDesc(String cpf);
}
