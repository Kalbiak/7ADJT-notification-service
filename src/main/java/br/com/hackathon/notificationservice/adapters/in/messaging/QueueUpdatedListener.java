// br.com.hackathon.notificationservice.adapters.in.messaging.QueueUpdatedListener

package br.com.hackathon.notificationservice.adapters.in.messaging;

import br.com.hackathon.notificationservice.application.port.in.SendQueueUpdateUseCase;
import br.com.hackathon.notificationservice.domain.QueueSnapshot;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class QueueUpdatedListener {

    private final SendQueueUpdateUseCase useCase;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class QueueUpdatedEvent {
        private String cpf;
        private Integer position;
        private String risk;
        private Integer etaMinutes;
        private String status;
        private String correlationId;
        private OffsetDateTime updatedAt;
    }

    @RabbitListener(queues = "#{queueUpdatedQueue.name}")
    public void onMessage(QueueUpdatedEvent e) {
        log.info("received queue-updated cpf={} pos={} status={}",
                e.getCpf(), e.getPosition(), e.getStatus());

        var snap = QueueSnapshot.builder()
                .cpf(e.getCpf())
                .position(e.getPosition() != null ? e.getPosition() : 0)
                .risk(e.getRisk() != null ? e.getRisk() : "DESCONHECIDO")
                .etaMinutes(e.getEtaMinutes() != null ? e.getEtaMinutes() : 0)
                .status(e.getStatus() != null ? e.getStatus() : "UNKNOWN")
                .build();

        useCase.onQueueUpdated(snap, e.getCorrelationId());
    }
}
