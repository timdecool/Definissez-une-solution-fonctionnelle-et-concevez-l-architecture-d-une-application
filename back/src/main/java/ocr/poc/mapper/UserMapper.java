package ocr.poc.mapper;

import ocr.poc.dto.UserProfileDTO;
import ocr.poc.dto.UserRequestDTO;
import ocr.poc.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserProfileDTO toDTO(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getEmail());
        dto.setId(String.valueOf(user.getId()));
        return dto;
    }

    public User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        return user;
    }
}
