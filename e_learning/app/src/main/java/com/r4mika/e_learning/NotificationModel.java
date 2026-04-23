package com.r4mika.e_learning;
public class NotificationModel {
    private String message;

    public NotificationModel() {
        // Default constructor required for Firebase
    }

    public NotificationModel(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
