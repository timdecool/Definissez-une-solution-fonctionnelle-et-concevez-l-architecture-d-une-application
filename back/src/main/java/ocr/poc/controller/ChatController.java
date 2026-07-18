package ocr.poc.controller;

import ocr.poc.dto.ChatMessageDto;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Date;

@Controller
public class ChatController {

    @MessageMapping("/chat")
    @SendTo("/topic/chat")
    public ChatMessageDto chat(String message) throws Exception {
        return new ChatMessageDto(1L, message, "me", new Date());
    }
}
