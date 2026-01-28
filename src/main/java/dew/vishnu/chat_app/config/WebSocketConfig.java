package dew.vishnu.chat_app.config;

import dew.vishnu.chat_app.websocket.StompUserInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * Central WebSocket + STOMP configuration + Inbound Channel Interceptor
 */
@Configuration
@EnableWebSocketMessageBroker // enables STOMP Handler, creates message broker , creates inbound and outbound channe
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    private final WebSocketProperties properties;
    private final StompUserInterceptor stompUserInterceptor;

    public WebSocketConfig(WebSocketProperties properties,StompUserInterceptor stompUserInterceptor){
        this.properties = properties;
        this.stompUserInterceptor = stompUserInterceptor;
    }

    /**
     * Configure message routing rules
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry){

        // Messages sent to /topic/** will be routed by broker
        registry.enableSimpleBroker(properties.getTopicPrefix());

        // Messages sent to /app/** will be routed to controllers
        registry.setApplicationDestinationPrefixes(properties.getAppPrefix());

    }

    /**
     * Register WebSocket endpoint
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry){
        registry.addEndpoint(properties.getEndpoint())//websocket connection url
                .setAllowedOriginPatterns("*")//Allow cross-origin request
                .withSockJS();// Enables SockJS fallback
    }

    /**
     * Register Inbounder channel Interceptor
     */
    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(stompUserInterceptor);
    }

}
