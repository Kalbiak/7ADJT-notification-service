package br.com.hackathon.notificationservice.adapters.out.persistence;

import br.com.hackathon.notificationservice.adapters.out.persistence.entity.NotificationEntity;
import br.com.hackathon.notificationservice.adapters.out.persistence.repo.SpringDataNotificationRepository;
import br.com.hackathon.notificationservice.domain.Channel;
import br.com.hackathon.notificationservice.domain.Notification;
import br.com.hackathon.notificationservice.domain.NotificationType;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class NotificationPersistenceAdapterTest {

    @Test
    void save_shouldMapBothWays() {
        var jpa = mock(SpringDataNotificationRepository.class);
        var sut = new NotificationPersistenceAdapter(jpa);

        when(jpa.save(any())).thenAnswer(inv -> {
            NotificationEntity e = inv.getArgument(0);
            return NotificationEntity.builder()
                    .id(7L).cpf(e.getCpf()).type(e.getType())
                    .title(e.getTitle()).message(e.getMessage()).channel(e.getChannel())
                    .createdAt(e.getCreatedAt()).delivered(e.isDelivered()).build();
        });

        var n = Notification.builder()
                .cpf("123").type(NotificationType.APPOINTMENT_CONFIRMED).title("t")
                .message("m").channel(Channel.PUSH)
                .createdAt(OffsetDateTime.now()).delivered(true).build();

        var out = sut.save(n);

        assertThat(out.getId()).isEqualTo(7L);
        verify(jpa).save(any(NotificationEntity.class));
    }

    @Test
    void list_shouldMapEntitiesToDomain() {
        var jpa = mock(SpringDataNotificationRepository.class);
        var sut = new NotificationPersistenceAdapter(jpa);

        var entity = NotificationEntity.builder()
                .id(1L).cpf("123").type(NotificationType.CALL_FOR_ATTENDANCE)
                .title("t").message("m").channel(Channel.SMS)
                .createdAt(OffsetDateTime.now()).delivered(true).build();

        when(jpa.findByCpfOrderByCreatedAtDesc("123")).thenReturn(List.of(entity));

        var list = sut.findByCpfOrderByCreatedAtDesc("123");
        assertThat(list).hasSize(1);
        assertThat(list.get(0).getChannel()).isEqualTo(Channel.SMS);
    }
}
