package model;

import java.sql.Timestamp;

public class Message {
    private int id;
    private int userId;
    private String message;
    private String response;
    private Timestamp timestamp;

    public Message() {}

    public Message(int userId, String message, String response) {
        this.userId = userId;
        this.message = message;
        this.response = response;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }

    public Timestamp getTimestamp() { return timestamp; }
    public void setTimestamp(Timestamp timestamp) { this.timestamp = timestamp; }
}
