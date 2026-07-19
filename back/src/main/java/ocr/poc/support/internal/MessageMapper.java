package ocr.poc.support.internal;

import ocr.poc.support.ChatMessageDto;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public ChatMessageDto toDto(Message message) {
        ChatMessageDto dto = new ChatMessageDto();
        dto.setId(String.valueOf(message.getId()));
        dto.setContent(message.getContent());
        dto.setAuthor(message.getAuthor());
        dto.setCreatedAt(message.getCreatedAt());
        dto.setAuthorType(String.valueOf(message.getAuthorType()));
        dto.setRequestId(String.valueOf(message.getRequestId()));
        return dto;
    }
}
