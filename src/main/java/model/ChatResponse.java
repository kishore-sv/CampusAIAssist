package model;

public class ChatResponse {
    private String text;
    private String status;

    public ChatResponse(String text, String status) {
        this.text = text;
        this.status = status;
    }

    public String getText() { return text; }
    public String getStatus() { return status; }
}
