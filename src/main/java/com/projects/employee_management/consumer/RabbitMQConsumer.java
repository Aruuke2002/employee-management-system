package com.projects.employee_management.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.queue.name}"})
    public void consume(String message) {
        LOGGER.info("📨 Received notification: {}", message);

        // You can add different logic based on message content
        if (message.contains("New employee created")) {
            LOGGER.info("🎉 Handling new employee creation event");
            // Send welcome email, notify HR, etc.
        } else if (message.contains("Employee updated")) {
            LOGGER.info("✏️ Handling employee update event");
            // Update search index, notify departments, etc.
        } else if (message.contains("Employee deleted")) {
            LOGGER.info("🗑️ Handling employee deletion event");
            // Clean up resources, archive data, etc.
        }
    }
}

