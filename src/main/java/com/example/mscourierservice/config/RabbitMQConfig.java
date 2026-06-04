package com.example.mscourierservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String COURIER_QUEUE = "courier.queue";
    public static final String COURIER_EXCHANGE = "courier.exchange";
    public static final String COURIER_ROUTING_KEY = "courier.routing.key";

    @Bean
    public Queue courierQueue() {
        return new Queue(COURIER_QUEUE, true);
    }

    @Bean
    public DirectExchange courierExchange() {
        return new DirectExchange(COURIER_EXCHANGE);
    }

    @Bean
    public Binding courierBinding() {
        return BindingBuilder
                .bind(courierQueue())
                .to(courierExchange())
                .with(COURIER_ROUTING_KEY);
    }
}
