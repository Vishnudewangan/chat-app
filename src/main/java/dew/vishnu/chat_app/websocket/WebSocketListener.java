package dew.vishnu.chat_app.websocket;

import dew.vishnu.chat_app.config.WebSocketProperties;
import dew.vishnu.chat_app.model.SystemMessage;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.security.Principal;


/**
 * Listener for CONNECT event and DISCONNECT event published by spring spring
 */
@Component
public class WebSocketListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final WebSocketProperties property;

    public WebSocketListener(SimpMessagingTemplate messagingTemplate, WebSocketProperties property){
        this.messagingTemplate = messagingTemplate;
        this.property = property;
    }

    // will broadcast to subscribed users if spring triggers SessionConnectedEvent
    @EventListener
    public void handleConnect(SessionConnectedEvent event) {
        notifySystem(event.getUser(), " joined the chat");
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {
        notifySystem(event.getUser(), " left the chat");
    }

    /* ===================== PRIVATE HELPERS ===================== */

    private void notifySystem(Principal user, String messageSuffix) {

        if (user == null) {
            // Happens for internal CONNECTED frames / heartbeats
            return;
        }

        messagingTemplate.convertAndSend(
                property.getChatTopic(),
                new SystemMessage(user.getName() + messageSuffix)
        );
    }
}

