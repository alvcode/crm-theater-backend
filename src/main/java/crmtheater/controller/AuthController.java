package crmtheater.controller;

import crmtheater.layer.application.DTO.user.EmailAndPasswordDTO;
import crmtheater.layer.application.DTO.user.UserDTO;
import crmtheater.layer.application.useCase.user.RegisterByEmailUseCase;
import crmtheater.request.auth.RegisterRequest;
import crmtheater.response.auth.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    private final RegisterByEmailUseCase registerByEmailUseCase;

    public AuthController(
            RegisterByEmailUseCase registerByEmailUseCase
    ) {
        this.registerByEmailUseCase = registerByEmailUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        UserDTO userDTO = this.registerByEmailUseCase.handle(
                new EmailAndPasswordDTO(request.email(), request.password())
        );

        return ResponseEntity.ok(UserResponse.from(userDTO));
    }
}
