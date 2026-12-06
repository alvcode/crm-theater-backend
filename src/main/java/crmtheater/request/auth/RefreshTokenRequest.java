package crmtheater.request.auth;

import crmtheater.layer.domain.dict.user.UserTokenDictionary;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record RefreshTokenRequest(
        @NotBlank
        @Length(min = UserTokenDictionary.TOKEN_LENGTH, max = UserTokenDictionary.TOKEN_LENGTH)
        String token,

        @NotBlank
        @Length(min = UserTokenDictionary.REFRESH_TOKEN_LENGTH, max = UserTokenDictionary.REFRESH_TOKEN_LENGTH)
        String refresh_token
) {
}
