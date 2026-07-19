package ocr.poc.support.internal;

import ocr.poc.support.ChatMessageDto;
import ocr.poc.shared.AccessDeniedException;
import ocr.poc.shared.security.CustomUserDetails;
import ocr.poc.support.SupportRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.UUID;

@Controller
public class ChatController {

    @Autowired
    SupportRequestService supportRequestService;

    @Autowired
    SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat/{requestId}/send")
    public void handleMessage(
            @DestinationVariable UUID requestId,
            ChatMessageDto message,
            Principal principal
    ) throws AccessDeniedException {
        UUID userId = extractUserId(principal);
        if(!supportRequestService.canAccessRequest(userId, requestId)) {
            throw new AccessDeniedException("Cette conversation ne vous appartient pas");
        }
        ChatMessageDto saved = supportRequestService.addMessage(requestId, message, userId);
        messagingTemplate.convertAndSend("/topic/chat/" + requestId, saved);
    }

    private UUID extractUserId(Principal principal) {
        if (principal instanceof UsernamePasswordAuthenticationToken authToken && authToken.getPrincipal() instanceof CustomUserDetails userDetails) {
            return userDetails.getUserId();
        }
        throw new IllegalStateException("Unauthenticated user");
    }
}
