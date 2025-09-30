package br.com.hackathon.notificationservice.application.port.in;

import br.com.hackathon.notificationservice.domain.QueueSnapshot;

public interface SendQueueUpdateUseCase {
    void onQueueUpdated(QueueSnapshot snapshot, String correlationId);
}
