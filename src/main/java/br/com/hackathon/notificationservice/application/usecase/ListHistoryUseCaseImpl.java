package br.com.hackathon.notificationservice.application.usecase;

import br.com.hackathon.notificationservice.application.port.in.ListHistoryUseCase;
import br.com.hackathon.notificationservice.application.port.out.NotificationRepository;
import br.com.hackathon.notificationservice.domain.Notification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListHistoryUseCaseImpl implements ListHistoryUseCase {
    private final NotificationRepository repository;

    @Override
    public List<Notification> listByCpf(String cpf) {
        return repository.findByCpfOrderByCreatedAtDesc(cpf);
    }
}
