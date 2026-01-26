package dew.vishnu.chat_app.controller;

import dew.vishnu.chat_app.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.Instant;

/**
 * WebSocket Controller
 * Handles messages sent to /app/**
 */

@Controller
public class ChatController {

    /**
     * Client sends message to:
     *   /app/chat.send
     *
     * Server broadcasts message to:
     *   /topic/chat
     */
    @MessageMapping("/chat.send")
    @SendTo("/topic/chat")
    public ChatMessage sendMessage(ChatMessage message) {

        // Add timestamp on server side
        message.setTimestamp(Instant.now());

        return message;
    }
}
