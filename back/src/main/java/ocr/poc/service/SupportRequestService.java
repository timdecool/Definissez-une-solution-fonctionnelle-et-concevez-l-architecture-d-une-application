package ocr.poc.service;

import ocr.poc.dto.ChatMessageDto;
import ocr.poc.dto.SupportRequestDto;
import ocr.poc.mapper.MessageMapper;
import ocr.poc.mapper.SupportRequestMapper;
import ocr.poc.model.Message;
import ocr.poc.model.SupportRequest;
import ocr.poc.model.User;
import ocr.poc.repository.MessageRepository;
import ocr.poc.repository.SupportRequestRepository;
import ocr.poc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SupportRequestService {

    @Autowired
    private SupportRequestRepository supportRequestRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SupportRequestMapper supportRequestMapper;

    @Autowired
    private MessageMapper messageMapper;

    public List<SupportRequestDto> getUserChats() {
        User user = userRepository.findByEmail(AuthService.getCurrentUser()).orElseThrow();
        return supportRequestRepository.findAllByUserIdAndType(user.getId(), "CHAT")
                .stream().map(supportRequestMapper::toDto)
                .collect(Collectors.toList());
    }

    public SupportRequestDto createChat() {
        User user = userRepository.findByEmail(AuthService.getCurrentUser()).orElseThrow();
        SupportRequest supportRequest = new SupportRequest();
        supportRequest.setStatus("ONGOING");
        supportRequest.setType("CHAT");
        supportRequest.setUserId(user.getId());
        SupportRequest saved = supportRequestRepository.save(supportRequest);
        return supportRequestMapper.toDto(saved);
    }

    public List<ChatMessageDto> getChatMessages(UUID supportRequestId) {
        return messageRepository.findAllByRequestId(supportRequestId).stream()
                .map(messageMapper::toDto).collect(Collectors.toList());
    }

    public ChatMessageDto addMessage(UUID requestId, ChatMessageDto messageDto, UUID userId) {
        User user = userRepository.findById(userId).orElseThrow();
        String author = Optional.ofNullable(user.getFirstName()).filter(String::isBlank).orElse("Client");
        Message message = new Message();
        message.setRequestId(requestId);
        message.setContent(messageDto.getContent());
        message.setAuthor(author);
        message.setAuthorType("Client");
        return messageMapper.toDto(messageRepository.save(message));
    }


}
