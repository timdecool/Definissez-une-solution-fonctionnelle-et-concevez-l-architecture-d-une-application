package ocr.poc.account;

import ocr.poc.account.internal.UserMapper;
import ocr.poc.account.internal.User;
import ocr.poc.account.internal.UserRepository;
import ocr.poc.shared.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.UUID;

/**
 * Service handling authentication logic and token generation.
 * Provides operations for registering an account, logging and retrieving user details.
 */
@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder encoder;


    public TokenDTO login(LoginDTO login) {
        return generateToken(login.getLogin(), login.getPassword());
    }

    public TokenDTO register(UserRequestDTO newUser)  {
        User user = userMapper.toEntity(newUser);
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return generateToken(newUser.getEmail(), newUser.getPassword());
    }
    public TokenDTO updateUser(String id, UserRequestDTO userDTO) {
        User user = userRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new NoSuchElementException("User not found with id " + id));

        User updatedUser = userMapper.toEntity(userDTO);
        updatedUser.setId(user.getId());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
            updatedUser.setPassword(encoder.encode(updatedUser.getPassword()));
        }
        else {
            updatedUser.setPassword(user.getPassword());
        }

        User savedUser = userRepository.save(updatedUser);

        TokenDTO token = new TokenDTO();
        token.setToken(jwtUtil.generateToken(savedUser.getEmail()));
        token.setUser(userMapper.toDTO(savedUser));
        return token;
    }

    public TokenDTO generateToken(String login, String password) {
        Authentication authentication;
        authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        login,
                        password
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        TokenDTO token = new TokenDTO();
        token.setToken(jwtUtil.generateToken(userDetails.getUsername()));

        User user = userRepository.findByEmail(userDetails.getUsername()).orElseThrow(
                () -> new NoSuchElementException("User not found with email " + userDetails.getUsername())
        );
        token.setUser(userMapper.toDTO(user));

        return token;
    }

    public UserProfileDTO getCurrentUserDetails() {
        User user = userRepository.findByEmail(getCurrentUser()).orElseThrow(
                () -> new NoSuchElementException("User not found with email " + getCurrentUser())
        );
        return userMapper.toDTO(user);
    }

    public User getAuthenticatedUser() {
        String userEmail = getCurrentUser();
        return userRepository.findByEmail(userEmail).orElseThrow();
    }

    public User findById(UUID id) {
        return userRepository.findById(id).orElseThrow();
    }

    public static String getCurrentUser() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

}

