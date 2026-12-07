package crmtheater.controller;

import crmtheater.layer.application.DTO.user.EmailAndPasswordDTO;
import crmtheater.layer.application.DTO.user.RefreshTokenDTO;
import crmtheater.layer.application.DTO.user.UserDTO;
import crmtheater.layer.application.useCase.user.LoginByEmailUseCase;
import crmtheater.layer.application.useCase.user.RefreshTokenUseCase;
import crmtheater.layer.application.useCase.user.RegisterByEmailUseCase;
import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.request.auth.EmailAndPasswordRequest;
import crmtheater.request.auth.RefreshTokenRequest;
import crmtheater.response.auth.UserResponse;
import crmtheater.response.auth.UserTokenResponse;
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
    private final LoginByEmailUseCase loginByEmailUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;

    public AuthController(
            RegisterByEmailUseCase registerByEmailUseCase,
            LoginByEmailUseCase loginByEmailUseCase,
            RefreshTokenUseCase refreshTokenUseCase
    ) {
        this.registerByEmailUseCase = registerByEmailUseCase;
        this.loginByEmailUseCase = loginByEmailUseCase;
        this.refreshTokenUseCase = refreshTokenUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody EmailAndPasswordRequest request) {
        UserDTO userDTO = this.registerByEmailUseCase.handle(
                new EmailAndPasswordDTO(request.email(), request.password())
        );

        return ResponseEntity.ok(UserResponse.from(userDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<UserTokenResponse> login(@Valid @RequestBody EmailAndPasswordRequest request) {
        UserTokenEntity userTokenEntity = this.loginByEmailUseCase.handle(
                new EmailAndPasswordDTO(request.email(), request.password())
        );

        return ResponseEntity.ok(UserTokenResponse.from(userTokenEntity));
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<UserTokenResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        UserTokenEntity userTokenEntity = this.refreshTokenUseCase.handle(
                new RefreshTokenDTO(request.token(), request.refresh_token())
        );

        return ResponseEntity.ok(UserTokenResponse.from(userTokenEntity));
    }
}
