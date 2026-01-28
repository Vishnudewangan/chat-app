package dew.vishnu.chat_app.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

/**
 * This class binds properties from application.yml
 *
 * chat.websocket.*
 *
 * into a strongly-typed Java object.
 */
@Component
@ConfigurationProperties(prefix = "chat.websocket") // Binds YAML keys
@Validated // Enables Validation at startup
public class WebSocketProperties {
    /**
     * WebSocket endpoint (example: /ws)
     */
    @NotBlank // App will FAIL to start if missing
    private String endpoint;

    /**
     * Prefix for client -> server communication
     * Example: /app/chat.send
     */
    @NotBlank
    private String appPrefix;

    /**
     * Prefix for broker -> client communication
     * Example: /topic/chat
     */
    @NotBlank
    private String topicPrefix;

    @NotBlank
    private String chatTopic;

    //===== Getters and Setters=====


    public String getTopicPrefix() {
        return topicPrefix;
    }

    public void setTopicPrefix(String topicPrefix) {
        this.topicPrefix = topicPrefix;
    }

    public String getAppPrefix() {
        return appPrefix;
    }

    public void setAppPrefix(String appPrefix) {
        this.appPrefix = appPrefix;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getChatTopic() {
        return chatTopic;
    }

    public void setChatTopic(String chatTopic) {
        this.chatTopic = topicPrefix + chatTopic;
    }
}
