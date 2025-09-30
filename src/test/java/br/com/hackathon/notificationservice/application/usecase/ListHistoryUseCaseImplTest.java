package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ListHistoryUseCaseImplTest {

    @Test
    void shouldDelegateToRepository() {
        var repo = mock(NotificationRepository.class);
        when(repo.findByCpfOrderByCreatedAtDesc("123")).thenReturn(List.of());
        var sut = new ListHistoryUseCaseImpl(repo);

        var out = sut.listByCpf("123");

        assertThat(out).isEmpty();
        verify(repo).findByCpfOrderByCreatedAtDesc("123");
    }
}
