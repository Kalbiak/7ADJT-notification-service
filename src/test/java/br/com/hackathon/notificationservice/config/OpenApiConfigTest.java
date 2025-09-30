package br.com.hackathon.notificationservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OpenApiConfigTest {

    @Test
    void api_shouldCreateOpenApiBean() {
        OpenAPI api = new OpenApiConfig().api();
        assertThat(api.getInfo().getTitle()).isEqualTo("Notification Service API");
    }
}
