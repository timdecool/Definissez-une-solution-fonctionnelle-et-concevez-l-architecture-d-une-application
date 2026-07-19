package ocr.poc.support;

import ocr.poc.account.AuthService;
import ocr.poc.support.internal.MessageMapper;
import ocr.poc.support.internal.SupportRequestMapper;
import ocr.poc.support.internal.Message;
import ocr.poc.support.internal.SupportRequest;
import ocr.poc.account.internal.User;
import ocr.poc.support.internal.MessageRepository;
import ocr.poc.support.internal.SupportRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Objects;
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
    private AuthService authService;

    @Autowired
    private SupportRequestMapper supportRequestMapper;

    @Autowired
    private MessageMapper messageMapper;

    public List<SupportRequestDto> getUserChats() {
        User user = authService.getAuthenticatedUser();
        return supportRequestRepository.findAllByUserIdAndType(user.getId(), RequestType.CHAT)
                .stream().map(supportRequestMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<SupportRequestDto> getAllChats() throws AccessDeniedException {
        User user = authService.getAuthenticatedUser();
        if (!user.getRole().equals("SUPPORT")) {
            throw new AccessDeniedException("Not allowed");
        }

        return supportRequestRepository.findAllByType(RequestType.CHAT)
                .stream()
                .map(supportRequestMapper::toDto)
                .collect(Collectors.toList());

    }

    public SupportRequestDto createChat() {
        User user = authService.getAuthenticatedUser();
        SupportRequest supportRequest = new SupportRequest();
        supportRequest.setType(RequestType.CHAT);
        supportRequest.setUserId(user.getId());
        SupportRequest saved = supportRequestRepository.save(supportRequest);
        return supportRequestMapper.toDto(saved);
    }

    public List<ChatMessageDto> getChatMessages(UUID supportRequestId) {
        return messageRepository.findAllByRequestId(supportRequestId).stream()
                .map(messageMapper::toDto).collect(Collectors.toList());
    }

    public ChatMessageDto addMessage(UUID requestId, ChatMessageDto messageDto, UUID userId) {
        User user = authService.findById(userId);
        AuthorType authorType;
        if(user.getRole().equals("SUPPORT")) {
            authorType = AuthorType.SUPPORT;
        }
        else {
            authorType = AuthorType.CLIENT;
        }

        String author = Optional.ofNullable(user.getFirstName()).filter(String::isBlank).orElse(String.valueOf(authorType));
        Message message = new Message();
        message.setRequestId(requestId);
        message.setContent(messageDto.getContent());
        message.setAuthor(author);
        message.setAuthorType(authorType);
        return messageMapper.toDto(messageRepository.save(message));
    }

    public boolean canAccessRequest(UUID userId, UUID requestId) {
        User user = authService.findById(userId);
        if(Objects.equals(user.getRole(), "SUPPORT")) {
            return true;
        }
        return supportRequestRepository.existsByUserIdAndId(userId, requestId);
    }
}
