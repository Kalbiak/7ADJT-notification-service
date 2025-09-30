package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.application.port.out.NotificationSender;
import br.com.hackathon.notificationservice.application.port.out.UserDirectory;
import br.com.hackathon.notificationservice.domain.Channel;
import br.com.hackathon.notificationservice.domain.Notification;
import br.com.hackathon.notificationservice.domain.NotificationType;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class SendManualNotificationUseCaseImplTest {

    private SendManualNotificationUseCaseImpl newSut(
            NotificationRepository repo,
            NotificationSender push,
            NotificationSender sms,
            UserDirectory dir
    ) {
        return new SendManualNotificationUseCaseImpl(repo, push, sms, dir);
    }

    @Test
    void push_ok_sendsOnlyPush_andSavesDelivered() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms  = mock(NotificationSender.class);
        var dir  = mock(UserDirectory.class);

        when(dir.findPushTokenByCpf("123")).thenReturn("device-token-123");
        when(repo.save(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));

        var sut = newSut(repo, push, sms, dir);

        sut.send("123", NotificationType.QUEUE_POSITION, "Titulo", "Mensagem", Channel.PUSH);

        verify(push).send(eq("device-token-123"), eq("Titulo"), eq("Mensagem"));
        verifyNoInteractions(sms);

        ArgumentCaptor<Notification> cap = ArgumentCaptor.forClass(Notification.class);
        verify(repo).save(cap.capture());
        Notification saved = cap.getValue();
        assertThat(saved.getCpf()).isEqualTo("123");
        assertThat(saved.getType()).isEqualTo(NotificationType.QUEUE_POSITION);
        assertThat(saved.getChannel()).isEqualTo(Channel.PUSH);
        assertThat(saved.isDelivered()).isTrue();
        assertThat(saved.getTitle()).isEqualTo("Titulo");
        assertThat(saved.getMessage()).isEqualTo("Mensagem");
    }

    @Test
    void sms_ok_sendsOnlySms_andSavesDelivered() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms  = mock(NotificationSender.class);
        var dir  = mock(UserDirectory.class);

        when(dir.findPhoneByCpf("999")).thenReturn("+551199999999");
        when(repo.save(any(Notification.class))).thenAnswer(inv -> inv.getArgument(0));

        var sut = newSut(repo, push, sms, dir);

        sut.send("999", NotificationType.CALL_FOR_ATTENDANCE, "SMS", "Body", Channel.SMS);

        verify(sms).send(eq("+551199999999"), eq("SMS"), eq("Body"));
        verifyNoInteractions(push);

        verify(repo).save(argThat(n ->
                n.getCpf().equals("999") &&
                        n.getType() == NotificationType.CALL_FOR_ATTENDANCE &&
                        n.getChannel() == Channel.SMS &&
                        n.isDelivered() &&
                        n.getTitle().equals("SMS") &&
                        n.getMessage().equals("Body")
        ));
    }

    @Test
    void push_destinationNull_throws_andDoesNotSendNorSave() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms  = mock(NotificationSender.class);
        var dir  = mock(UserDirectory.class);

        when(dir.findPushTokenByCpf("000")).thenReturn(null);

        var sut = newSut(repo, push, sms, dir);

        assertThatThrownBy(() ->
                sut.send("000", NotificationType.QUEUE_POSITION, "t", "m", Channel.PUSH)
        )
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Destino não encontrado");

        verifyNoInteractions(push, sms);
        verify(repo, never()).save(any());
    }

    @Test
    void sms_destinationBlank_throws_andDoesNotSendNorSave() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms  = mock(NotificationSender.class);
        var dir  = mock(UserDirectory.class);

        when(dir.findPhoneByCpf("111")).thenReturn("   ");

        var sut = newSut(repo, push, sms, dir);

        assertThatThrownBy(() ->
                sut.send("111", NotificationType.CALL_FOR_ATTENDANCE, "t", "m", Channel.SMS)
        )
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Destino não encontrado");

        verifyNoInteractions(push, sms);
        verify(repo, never()).save(any());
    }

    @Test
    void nullChannel_hitsDefaultBranch_andThrowsNullPointerException() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms  = mock(NotificationSender.class);
        var dir  = mock(UserDirectory.class);

        // configurar diretório só para não influenciar; não será chamado
        var sut = newSut(repo, push, sms, dir);

        assertThatThrownBy(() ->
                sut.send("123", NotificationType.QUEUE_POSITION, "t", "m", null)
        ).isInstanceOf(NullPointerException.class);

        verifyNoInteractions(push, sms, repo);
    }
}
