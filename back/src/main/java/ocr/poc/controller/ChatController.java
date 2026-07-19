package ocr.poc.controller;

import ocr.poc.dto.ChatMessageDto;
import ocr.poc.model.Message;
import ocr.poc.service.SupportRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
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
    @SendTo("/topic/chat")
    public void handleMessage(
            @DestinationVariable UUID requestId,
            ChatMessageDto message,
            Principal principal
    ) throws Exception {
//        UUID userId = extractUserId(principal);
        ChatMessageDto saved = supportRequestService.addMessage(requestId, message, UUID.fromString("uou"));
        messagingTemplate.convertAndSend("/topic/chat/" + requestId);
    }
}
