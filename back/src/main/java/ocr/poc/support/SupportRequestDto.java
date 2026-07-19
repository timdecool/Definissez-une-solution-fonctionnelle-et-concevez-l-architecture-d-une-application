package ocr.poc.support;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupportRequestDto {
    String requestId;
    String type;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
