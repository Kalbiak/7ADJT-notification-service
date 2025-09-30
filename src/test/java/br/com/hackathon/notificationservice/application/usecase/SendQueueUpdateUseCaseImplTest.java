package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.application.port.out.NotificationSender;
import br.com.hackathon.notificationservice.application.port.out.UserDirectory;
import br.com.hackathon.notificationservice.domain.QueueSnapshot;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class SendQueueUpdateUseCaseImplTest {

    private SendQueueUpdateUseCaseImpl newSut(NotificationRepository r, NotificationSender push, NotificationSender sms, UserDirectory dir) {
        return new SendQueueUpdateUseCaseImpl(r, push, sms, dir);
    }

    @Test
    void calledStatus_sendsPushAndSms_andSavesBoth() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms = mock(NotificationSender.class);
        var dir = mock(UserDirectory.class);
        when(dir.findPushTokenByCpf("123")).thenReturn("ptok");
        when(dir.findPhoneByCpf("123")).thenReturn("+55");

        var sut = newSut(repo, push, sms, dir);

        var snap = QueueSnapshot.builder()
                .cpf("123").position(1).etaMinutes(0).risk("ALTO").status("CALLED").build();

        sut.onQueueUpdated(snap, "corr");

        verify(push).send(eq("ptok"), anyString(), anyString());
        verify(sms).send(eq("+55"), anyString(), anyString());
        verify(repo, times(2)).save(any());
    }

    @Test
    void nonCalledStatus_sendsOnlyPush_andSavesOnce() {
        var repo = mock(NotificationRepository.class);
        var push = mock(NotificationSender.class);
        var sms = mock(NotificationSender.class);
        var dir = mock(UserDirectory.class);
        when(dir.findPushTokenByCpf("321")).thenReturn("pt2");

        var sut = newSut(repo, push, sms, dir);

        var snap = QueueSnapshot.builder()
                .cpf("321").position(3).etaMinutes(15).risk("MEDIO").status("WAITING").build();

        sut.onQueueUpdated(snap, "c2");

        verify(push).send(eq("pt2"), anyString(), anyString());
        verifyNoInteractions(sms);
        verify(repo, times(1)).save(any());
    }
}
