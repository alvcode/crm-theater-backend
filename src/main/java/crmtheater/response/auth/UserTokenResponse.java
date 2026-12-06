package crmtheater.response.auth;

import crmtheater.layer.domain.entity.UserTokenEntity;

public record UserTokenResponse(
        int user_id,
        String token,
        String refresh_token,
        int expired_at
) {
    public static UserTokenResponse from(UserTokenEntity in) {
        return new UserTokenResponse(
                in.getUserId(),
                in.getToken(),
                in.getRefreshToken(),
                in.getExpiredAt()
        );
    }
}
