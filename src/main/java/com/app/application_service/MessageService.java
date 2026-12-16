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
       Scanner scanner = new Scanner(System.in);

       while (true) {
           System.out.println("Enter message:");
           String message = scanner.nextLine();
           kafkaProducerService.sendEvent(message);
       }

    }

}
