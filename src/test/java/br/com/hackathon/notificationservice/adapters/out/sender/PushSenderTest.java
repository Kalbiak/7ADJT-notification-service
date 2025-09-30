package br.com.hackathon.notificationservice.adapters.out.sender;

import org.junit.jupiter.api.Test;

class PushSenderTest {
    @Test
    void send_shouldLogWithoutErrors() {
        new PushSender().send("tok", "t", "m");
    }
}