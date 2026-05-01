package org.example.rabbitmqcertification.controller;

import org.example.rabbitmqcertification.producer.RabbitMQProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ExamController {

    private final RabbitMQProducer rabbitMQProducer;

    public ExamController(RabbitMQProducer rabbitMQProducer) {
        this.rabbitMQProducer = rabbitMQProducer;
    }

    @PostMapping("/publish")
    public String submitExam() {
        String examResult = "Hi CloudAMQP, this was fun!";
        rabbitMQProducer.sendMessage(examResult);
        rabbitMQProducer.cleanup();
        return examResult;
    }
}
