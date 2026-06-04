package com.example.mscourierservice.consumer;

import com.example.mscourierservice.config.RabbitMQConfig;
import com.example.mscourierservice.enums.CourierStatus;
import com.example.mscourierservice.events.OrderAssignedEvent;
import com.example.mscourierservice.service.CourierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import static com.example.mscourierservice.config.RabbitMQConfig.COURIER_QUEUE;
import static com.example.mscourierservice.enums.CourierStatus.BUSY;

@RequiredArgsConstructor
@Slf4j
@Component
public class CourierConsumer {
    private final CourierService courierService;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = COURIER_QUEUE)
    public void handleOrderAssigned(String message){
        log.info("CourierConsumer.handleOrderAssigned.start message: {}", message);
        try {
            var event = objectMapper.readValue(message, OrderAssignedEvent.class);
            courierService.updateCourierStatus(event.getCourierId(), BUSY);
            log.info("CourierConsumer.handleOrderAssigned.end event: {}", event);
        } catch (Exception ex) {
            log.error("Failed to process courier message: {}", message, ex);
            throw new RuntimeException(ex);
        }
    }
}
