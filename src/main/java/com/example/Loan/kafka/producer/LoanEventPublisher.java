package com.example.Loan.kafka.producer;

import com.example.Loan.kafka.event.LoanEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class LoanEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public LoanEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(String topic, LoanEvent event) {
        kafkaTemplate.send(topic, event.getApplicationId().toString(), event);
    }
}
