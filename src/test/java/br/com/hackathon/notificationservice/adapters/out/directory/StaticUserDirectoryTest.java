package br.com.hackathon.notificationservice.adapters.out.directory;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StaticUserDirectoryTest {

    @Test
    void shouldReturnKnownValuesOrNull() {
        var dir = new StaticUserDirectory();
        assertThat(dir.findPhoneByCpf("12345678900")).isEqualTo("+5511999990000");
        assertThat(dir.findPushTokenByCpf("12345678900")).isEqualTo("device-token-123");
        assertThat(dir.findPhoneByCpf("000")).isNull();
        assertThat(dir.findPushTokenByCpf("000")).isNull();
    }
}
