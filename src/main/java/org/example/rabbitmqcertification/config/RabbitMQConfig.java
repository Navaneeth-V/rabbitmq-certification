package org.example.rabbitmqcertification.config;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.name}")
    public String queueName;

    @Value("${rabbitmq.exchange.name}")
    public String exchange;

    @Value("${rabbitmq.routing.key}")
    public String routingKey;

    @Bean
    public Exchange exchange() {
        return new DirectExchange(exchange, true, false);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder
                .bind(new Queue(queueName, true))
                .to(exchange())
                .with(routingKey)
                .noargs();
    }


}
