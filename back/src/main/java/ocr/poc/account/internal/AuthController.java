package ocr.poc.account.internal;

import ocr.poc.account.LoginDTO;
import ocr.poc.account.TokenDTO;
import ocr.poc.account.UserProfileDTO;
import ocr.poc.account.UserRequestDTO;
import ocr.poc.account.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody LoginDTO login) {
        return ResponseEntity.ok(authService.login(login));
    }

    @PostMapping("/register")
    public ResponseEntity<TokenDTO> register(@RequestBody UserRequestDTO user) {
        return ResponseEntity.ok(authService.register(user));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileDTO> me() {
        return ResponseEntity.ok(authService.getCurrentUserDetails());
    }
}
