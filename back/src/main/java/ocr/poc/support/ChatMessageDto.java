package ocr.poc.support;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessageDto {
    private String id;
    private String requestId;
    private String content;
    private String author;
    private String authorType;
    private LocalDateTime createdAt;
}
