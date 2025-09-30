package br.com.hackathon.notificationservice.adapters.out.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
@EnableConfigurationProperties(RabbitProps.class)
public class RabbitMQConfig {

    @Bean
    public TopicExchange exchange(RabbitProps p) {
        return ExchangeBuilder.topicExchange(p.exchange()).durable(true).build();
    }

    @Bean
    public Queue queueUpdatedQueue(RabbitProps p) {
        return QueueBuilder.durable(p.queueQueueUpdated()).build();
    }

    @Bean
    public Binding bindQueueUpdated(TopicExchange exchange, Queue queueUpdatedQueue, RabbitProps p) {
        return BindingBuilder.bind(queueUpdatedQueue).to(exchange).with(p.rkQueueUpdated());
    }

    @Bean
    public MessageConverter jacksonMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory cf, MessageConverter converter) {
        var f = new SimpleRabbitListenerContainerFactory();
        f.setConnectionFactory(cf);
        f.setMessageConverter(converter);
        f.setDefaultRequeueRejected(false);
        return f;
    }
}
