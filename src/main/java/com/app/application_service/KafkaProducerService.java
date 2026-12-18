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

    @Autowired
    public KafkaProducerService(KafkaTemplate<String, Event> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // Отправляет событие в Kafka
    public void sendEvent(String text) {
        Message message =  new Message();
        message.setText(text);
        Event event =  new Event();
        event.setMessage(message);
        // Отправка сообщения в топик. KafkaTemplate сериализует event в JSON и отправляет его брокеру.
        kafkaTemplate.send(TOPIC, event);
    }
}
