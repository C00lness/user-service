package com.example.user_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "user-check", groupId = "user-group")
    public void consumeUserCheck(String message) {
        System.out.println("📩 Получено сообщение из Kafka: " + message);
        // Здесь будет логика проверки пользователя
        // Например, парсим userId и проверяем
    }
}
