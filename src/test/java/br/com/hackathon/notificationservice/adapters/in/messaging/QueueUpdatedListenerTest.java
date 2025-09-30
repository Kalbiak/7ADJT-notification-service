package br.com.hackathon.notificationservice.adapters.in.messaging;

import br.com.hackathon.notificationservice.application.port.in.SendQueueUpdateUseCase;
import br.com.hackathon.notificationservice.domain.QueueSnapshot;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class QueueUpdatedListenerTest {

    @Test
    void shouldForwardEventToUseCase() {
        var uc = mock(SendQueueUpdateUseCase.class);
        var sut = new QueueUpdatedListener(uc);

        var evt = new QueueUpdatedListener.QueueUpdatedEvent();
        evt.setCpf("123");
        evt.setPosition(5);
        evt.setRisk("ALTO");
        evt.setEtaMinutes(12);
        evt.setStatus("WAITING");
        evt.setCorrelationId("corr-1");

        sut.onMessage(evt);

        ArgumentCaptor<QueueSnapshot> cap = ArgumentCaptor.forClass(QueueSnapshot.class);
        verify(uc).onQueueUpdated(cap.capture(), eq("corr-1"));

        var snap = cap.getValue();
        assertThat(snap.cpf()).isEqualTo("123");
        assertThat(snap.position()).isEqualTo(5);
        assertThat(snap.risk()).isEqualTo("ALTO");
        assertThat(snap.etaMinutes()).isEqualTo(12);
        assertThat(snap.status()).isEqualTo("WAITING");
    }

    @Test
    void shouldApplyDefaultsWhenNulls() {
        var uc = mock(SendQueueUpdateUseCase.class);
        var sut = new QueueUpdatedListener(uc);

        var evt = new QueueUpdatedListener.QueueUpdatedEvent();
        evt.setCpf("999");
        evt.setCorrelationId("c2");

        sut.onMessage(evt);

        ArgumentCaptor<QueueSnapshot> cap = ArgumentCaptor.forClass(QueueSnapshot.class);
        verify(uc).onQueueUpdated(cap.capture(), eq("c2"));

        var snap = cap.getValue();
        assertThat(snap.cpf()).isEqualTo("999");
        assertThat(snap.position()).isEqualTo(0);
        assertThat(snap.risk()).isEqualTo("DESCONHECIDO");
        assertThat(snap.etaMinutes()).isEqualTo(0);
        assertThat(snap.status()).isEqualTo("UNKNOWN");
    }
}
