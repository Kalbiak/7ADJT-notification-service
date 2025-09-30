package br.com.hackathon.notificationservice.adapters.out.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.MessageConverter;

import static org.assertj.core.api.Assertions.assertThat;

class RabbitMQConfigTest {

    @Test
    void shouldCreateBeans() {
        var cfg = new RabbitMQConfig();
        var props = new RabbitProps("ex", "rk.updated", "q.updated");

        TopicExchange ex = cfg.exchange(props);
        Queue q = cfg.queueUpdatedQueue(props);
        Binding b = cfg.bindQueueUpdated(ex, q, props);
        MessageConverter conv = cfg.jacksonMessageConverter(new ObjectMapper());
        SimpleRabbitListenerContainerFactory lcf =
                cfg.rabbitListenerContainerFactory(new CachingConnectionFactory("localhost"), conv);

        assertThat(ex.getName()).isEqualTo("ex");
        assertThat(q.getName()).isEqualTo("q.updated");
        assertThat(b).isNotNull();
        assertThat(conv).isNotNull();
        assertThat(lcf).isNotNull();
    }
}
