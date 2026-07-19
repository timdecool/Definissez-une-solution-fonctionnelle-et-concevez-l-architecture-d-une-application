package ocr.poc.mapper;

import ocr.poc.dto.SupportRequestDto;
import ocr.poc.model.SupportRequest;
import org.springframework.stereotype.Component;

@Component
public class SupportRequestMapper {

    public SupportRequestDto toDto(SupportRequest supportRequest) {
        SupportRequestDto dto = new SupportRequestDto();
        dto.setRequestId(String.valueOf(supportRequest.getId()));
        dto.setType(supportRequest.getType());
        dto.setCreatedAt(supportRequest.getCreatedAt());
        dto.setUpdatedAt(supportRequest.getUpdatedAt());
        return dto;
    }
}
