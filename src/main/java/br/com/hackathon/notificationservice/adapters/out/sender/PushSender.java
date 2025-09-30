package br.com.hackathon.notificationservice.adapters.out.sender;

import br.com.hackathon.notificationservice.application.port.out.NotificationSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("pushSender")
public class PushSender implements NotificationSender {
    @Override
    public void send(String destination, String title, String message) {
        log.info("[PUSH] to={} | {} - {}", destination, title, message);
    }
}
