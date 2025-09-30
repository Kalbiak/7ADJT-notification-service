package br.com.hackathon.notificationservice.domain;

import lombok.Builder;

@Builder
public record QueueSnapshot(
        String cpf,
        String risk,
        int position,
        int etaMinutes,
        String status
) {
}
