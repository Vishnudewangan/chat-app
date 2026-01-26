package dew.vishnu.chat_app.websocket;


import org.jspecify.annotations.Nullable;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;

public class StompUserInterceptor implements ChannelInterceptor {

    @Override
    public @Nullable Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);

        if(StompCommand.CONNECT.equals(accessor.getCommand())){
            String username = accessor.getFirstNativeHeader("username");

            if(username == null || username.isBlank()){
                throw new IllegalArgumentException("Username is required");
            }

            //Store username in STOMP session (server memory)
            accessor.getSessionAttributes().put("username",username);
        }
        return message;
    }
}
