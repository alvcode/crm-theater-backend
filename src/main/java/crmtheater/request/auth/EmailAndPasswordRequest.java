package crmtheater.request.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record EmailAndPasswordRequest(
        @NotBlank
        @Email
        @Length(max = 255)
        String email,

        @NotBlank
        @Length(max = 255)
        String password
) {}
