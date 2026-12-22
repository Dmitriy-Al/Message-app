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
    public void sendEvent(Integer partition, String key, String text) {
        Message message =  new Message();
        message.setText(text);
        Event event =  new Event();
        event.setMessage(message);
        /*
        Отправка сообщения в топик. KafkaTemplate сериализует event в JSON и отправляет его брокеру.
        Вариант 1: без ключа — сообщения распределятся по партициям более-менее равномерно
        kafkaTemplate.send("message-events", event);

        Вариант 2: с ключом — все сообщения с этим ключом попадут в одну партицию, key — это ключ
        сообщения. Он определяет, в какую партицию попадёт сообщение вычисляя номер партиции по
        хэшу. Без ключа сообщения распределяются по партициям более-менее равномерно
        (round-robin или sticky), и порядок между ними не гарантируется. Одинаковый ключ → одна и
        та же партиция
        kafkaTemplate.send(TOPIC, key, event);
        */
        // Явное указание партиции → предсказуемо и гарантированно сохраняется порядок
        kafkaTemplate.send(TOPIC, 0, key, event);

    }
}



