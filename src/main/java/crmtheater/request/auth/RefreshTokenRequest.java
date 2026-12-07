package crmtheater.request.auth;

import crmtheater.layer.domain.dict.user.UserTokenDictionary;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record RefreshTokenRequest(
        @NotBlank
        @Length(min = UserTokenDictionary.TOKEN_LENGTH, max = UserTokenDictionary.TOKEN_LENGTH)
        @Pattern(regexp = "^[^\\s]+$", message = "{error_invalid_pattern}")
        String token,

        @NotBlank
        @Length(min = UserTokenDictionary.REFRESH_TOKEN_LENGTH, max = UserTokenDictionary.REFRESH_TOKEN_LENGTH)
        @Pattern(regexp = "^[^\\s]+$", message = "{error_invalid_pattern}")
        String refresh_token
) {
}
