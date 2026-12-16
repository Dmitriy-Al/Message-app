package com.app.application_service;

import org.springframework.stereotype.Component;

@Component
public class Message {

    private String Text;

    public String getText() {
        return Text;
    }

    public void setText(String text) {
        this.Text = text;
    }
}
