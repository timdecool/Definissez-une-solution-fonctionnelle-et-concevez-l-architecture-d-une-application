package ocr.poc.controller;

import ocr.poc.dto.LoginDTO;
import ocr.poc.dto.TokenDTO;
import ocr.poc.dto.UserProfileDTO;
import ocr.poc.dto.UserRequestDTO;
import ocr.poc.service.AuthService;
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
