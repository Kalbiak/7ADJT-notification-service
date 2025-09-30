package br.com.hackathon.notificationservice.adapters.out.persistence.repo;

import br.com.hackathon.notificationservice.adapters.out.persistence.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataNotificationRepository extends JpaRepository<NotificationEntity, Long> {
    List<NotificationEntity> findByCpfOrderByCreatedAtDesc(String cpf);
}
