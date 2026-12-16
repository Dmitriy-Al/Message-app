package com.app.application_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    /*   KafkaTemplate — класс из модуля Spring для работы с Apache Kafka,
    удобная обёртка (шаблон) вокруг нативного Kafka Producer. Шаблон
    для отправки сообщений в Kafka (Key = String, Value = Event) */
    private final KafkaTemplate<String, Event> kafkaTemplate;

    // Имя топика, в который отправляются сообщения
    private static final String TOPIC = "message-events";

    private final Message message;

    private final Event event;


    @Autowired
    public KafkaProducerService(KafkaTemplate<String, Event> kafkaTemplate, Event event, Message message) {
        this.kafkaTemplate = kafkaTemplate;
        this.message = message;
        this.event = event;
    }

    // Отправляет событие в Kafka
    public void sendEvent(String text) {
        message.setText(text);
        // Отправка сообщения в топик. KafkaTemplate сериализует event в JSON и отправляет его брокеру.
        kafkaTemplate.send(TOPIC, event);
    }
}
