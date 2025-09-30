package br.com.hackathon.notificationservice.adapters.in.web;

import br.com.hackathon.notificationservice.adapters.in.web.dto.ManualNotificationRequest;
import br.com.hackathon.notificationservice.application.port.in.ListHistoryUseCase;
import br.com.hackathon.notificationservice.application.port.in.SendManualNotificationUseCase;
import br.com.hackathon.notificationservice.domain.Channel;
import br.com.hackathon.notificationservice.domain.Notification;
import br.com.hackathon.notificationservice.domain.NotificationType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class NotificationControllerTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void send_shouldCallUseCaseAndReturn200() throws Exception {
        var manual = mock(SendManualNotificationUseCase.class);
        var history = mock(ListHistoryUseCase.class);
        var mvc = standaloneSetup(new NotificationController(manual, history)).build();

        var req = new ManualNotificationRequest("12345678900",
                NotificationType.CALL_FOR_ATTENDANCE, "Hello", "World", Channel.PUSH);

        mvc.perform(post("/api/v1/notifications/send")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Enviado"));

        verify(manual).send(eq("12345678900"), eq(NotificationType.CALL_FOR_ATTENDANCE),
                eq("Hello"), eq("World"), eq(Channel.PUSH));
    }

    @Test
    void history_shouldReturnList() throws Exception {
        var manual = mock(SendManualNotificationUseCase.class);
        var history = mock(ListHistoryUseCase.class);

        var sample = Notification.builder()
                .id(1L).cpf("123").title("t").message("m")
                .type(NotificationType.APPOINTMENT_CONFIRMED).channel(Channel.PUSH)
                .createdAt(OffsetDateTime.now()).delivered(true).build();
        when(history.listByCpf("123")).thenReturn(List.of(sample));

        MockMvc mvc = standaloneSetup(new NotificationController(manual, history)).build();

        mvc.perform(get("/api/v1/notifications/history/123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("OK"))
                .andExpect(jsonPath("$.data[0].cpf").value("123"));
    }
}
