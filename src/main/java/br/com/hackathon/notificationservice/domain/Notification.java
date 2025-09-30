package br.com.hackathon.notificationservice.domain;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Notification {
    private Long id;
    private String cpf;
    private NotificationType type;
    private String title;
    private String message;
    private Channel channel;
    private OffsetDateTime createdAt;
    private boolean delivered;
}
