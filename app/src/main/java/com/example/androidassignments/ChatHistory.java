package com.example.androidassignments;

import java.util.ArrayList;

public class ChatHistory {
    private final ArrayList<String> messages = new ArrayList<>();

    public void addMessage(String message) {
        if (message != null && !message.trim().isEmpty()) {
            messages.add(message);
        }
    }

    public String getMessage(int index) {
        if (index >= 0 && index < messages.size()) {
            return messages.get(index);
        }
        return null;
    }

    public int getSize() {
        return messages.size();
    }

    public void clear() {
        messages.clear();
    }
}