package in.assignment.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.assignment.config.JwtService;
import in.assignment.dto.AdminLoginRequest;
import in.assignment.dto.AdminLoginResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/leads/admin")
@RequiredArgsConstructor
public class AdminAuthController {

    private final JwtService jwtService;

    @Value("${admin.username}")
    private String adminUsername;

    @Value("${admin.password}")
    private String adminPassword;


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AdminLoginRequest request) 
    {

        if (adminUsername.equals(request.getUsername()) &&
            adminPassword.equals(request.getPassword()))
        {
            String token = jwtService.generateToken(request.getUsername());

            return ResponseEntity.ok(new AdminLoginResponse(
                            token,
                            "Bearer"
                    )
            );
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }
}