package ocr.poc.config;

import ocr.poc.shared.security.JwtAuthFilter;
import ocr.poc.shared.security.JwtAuthenticationResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    private final JwtAuthenticationResolver authResolver;

    public WebSocketConfig(JwtAuthenticationResolver authResolver) {
        this.authResolver = authResolver;
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        config.enableSimpleBroker("/topic");
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/chat-ws").setAllowedOrigins("*");
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

                if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                    String jwt = parseJwt(accessor);
                    UsernamePasswordAuthenticationToken auth = authResolver.resolve(jwt);
                    if (auth == null) {
                        throw new MessagingException("Authentication required");
                    }
                    accessor.setUser(auth);
                }
                return message;
            }
        });
    }

    private String parseJwt(StompHeaderAccessor accessor) {
        String headerAuth = accessor.getFirstNativeHeader("Authorization");
        if (headerAuth != null && headerAuth.startsWith(JwtAuthFilter.BEARER_)) {
            return headerAuth.substring(JwtAuthFilter.BEARER_.length());
        }
        return null;
    }
}
