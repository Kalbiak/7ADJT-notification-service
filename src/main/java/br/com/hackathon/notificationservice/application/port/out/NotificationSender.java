package br.com.hackathon.notificationservice.application.port.out;

public interface NotificationSender {
    void send(String destination, String title, String message);
}
