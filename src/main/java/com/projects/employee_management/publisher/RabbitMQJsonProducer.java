package com.projects.employee_management.publisher;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.projects.employee_management.dto.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class RabbitMQJsonProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.json.key}")
    private String routingJsonKey;

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQJsonProducer.class);

    private final RabbitTemplate rabbitTemplate;

    public RabbitMQJsonProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendJsonMessage(User user) {
        try {
            LOGGER.info("Sending User object to RabbitMQ -> {}", user);
            // Send the User object directly - let RabbitTemplate handle conversion
            rabbitTemplate.convertAndSend(exchange, routingJsonKey, user);
        } catch (Exception e) {
            LOGGER.error("Error sending User object to RabbitMQ: {}", e.getMessage(), e);
        }
    }
}

//public void sendJsonMessage(User user) {
//    try {
//        ObjectMapper objectMapper = new ObjectMapper();
//        String jsonMessage = objectMapper.writeValueAsString(user);
//
//        LOGGER.info("Sending JSON: {}", jsonMessage);
//
//        // Send as plain string
//        rabbitTemplate.convertAndSend(exchange, routingJsonKey, jsonMessage);
//
//    } catch (Exception e) {
//        LOGGER.error("Error sending message: {}", e.getMessage());
//    }
//}