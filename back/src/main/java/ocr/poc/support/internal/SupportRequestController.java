package ocr.poc.support.internal;


import ocr.poc.support.ChatMessageDto;
import ocr.poc.support.SupportRequestDto;
import ocr.poc.support.SupportRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/support-requests")
public class SupportRequestController {

    @Autowired
    private SupportRequestService supportRequestService;

    @GetMapping("/chats")
    public ResponseEntity<List<SupportRequestDto>> getChats() {
        return ResponseEntity.ok(supportRequestService.getUserChats());
    }

    @GetMapping("/chats/all")
    public ResponseEntity<List<SupportRequestDto>> getAllChats() throws AccessDeniedException {
        return ResponseEntity.ok(supportRequestService.getAllChats());
    }

    @PostMapping("/chats")
    public ResponseEntity<SupportRequestDto> createChat() {
        return ResponseEntity.ok(supportRequestService.createChat());
    }

    @GetMapping("/chats/{id}")
    public ResponseEntity<List<ChatMessageDto>> getChatMessages(@PathVariable String id) {
        return ResponseEntity.ok(supportRequestService.getChatMessages(UUID.fromString(id)));
    }
}
