package ocr.poc.controller;


import ocr.poc.service.SupportRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/support-requests")
public class SupportRequestController {

    @Autowired
    private SupportRequestService supportRequestService;

    @GetMapping("/chats")
    public ResponseEntity<?> getChats() {
        return ResponseEntity.ok(supportRequestService.getUserChats());
    }

    @PostMapping("/chats")
    public ResponseEntity<?> createChat() {
        return ResponseEntity.ok(supportRequestService.createChat());
    }

    @GetMapping("/chats/{id}")
    public ResponseEntity<?> getChatMessages(@PathVariable String id) {
        return ResponseEntity.ok(supportRequestService.getChatMessages(UUID.fromString(id)));
    }
}
