package dew.vishnu.chat_app.model;

import java.time.Instant;

/**
 * Chat message payload
 * Serialized to JSON and sent via STOMP
 */
public class ChatMessage {

    private String sender;
    private String content;

    // Server-generated timestamp
    private Instant timestamp;

    public ChatMessage() {}

    public ChatMessage(String sender, String content, Instant timestamp) {
        this.sender = sender;
        this.content = content;
        this.timestamp = timestamp;
    }

    // ===== Getters & Setters =====

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
