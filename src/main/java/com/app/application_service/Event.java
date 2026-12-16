package com.app.application_service;

import org.springframework.stereotype.Component;

@Component
public class Event {

    private final Message message;

    public Event(Message message) {
        this.message = message;
    }

    public Message getMessage() {
        return message;
    }

}
