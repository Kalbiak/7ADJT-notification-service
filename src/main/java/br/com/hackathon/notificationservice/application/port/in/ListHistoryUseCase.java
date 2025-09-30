package br.com.hackathon.notificationservice.application.port.in;

import br.com.hackathon.notificationservice.domain.Notification;

import java.util.List;

public interface ListHistoryUseCase {
    List<Notification> listByCpf(String cpf);
}
