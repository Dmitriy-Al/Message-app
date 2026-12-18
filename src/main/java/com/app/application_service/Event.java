package com.app.application_service;

public class Event {

    private Message message;

    public Event() {
    }

    public Event(Message message) {
        this.message = message;
    }

    public Message getMessage() {
        return message;
    }

    public void setMessage(Message message) {
        this.message = message;
    }
}