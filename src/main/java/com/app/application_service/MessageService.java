package com.app.application_service;

import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class MessageService implements CommandLineRunner {

    private final KafkaProducerService kafkaProducerService;

    public MessageService(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    public void run(String @NonNull ... args) {
        System.out.println("START\n");
        Scanner intScanner = new Scanner(System.in);
        Scanner keytScanner = new Scanner(System.in);
        Scanner textScanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nВведите номер партиции");
            Integer partition = intScanner.nextInt();
            System.out.println("Номер партиции = " + partition + " Введите текст - ключ");
            String key = keytScanner.nextLine();
            System.out.println("Номер партиции = " + partition + ", ключ = " + key + "Введите сообщение");
            String message = textScanner.nextLine();

            // Отправка сообщения в Kafka
            kafkaProducerService.sendEvent(partition, key, message);
        }
    }

}
