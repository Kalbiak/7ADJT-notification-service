package br.com.hackathon.notificationservice.adapters.out.sender;

import org.junit.jupiter.api.Test;

class SmsSenderTest {
    @Test
    void send_shouldLogWithoutErrors() {
        new SmsSender().send("phone", "t", "m");
    }
}