package com.r4mika.ready4studyadminpannel;

public class Notification {
    private String id;
    private String message;
    private String timestamp;

    public Notification() {
        // Required for Firebase
    }

    public Notification(String id, String message, String timestamp) {
        this.id = id;
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
