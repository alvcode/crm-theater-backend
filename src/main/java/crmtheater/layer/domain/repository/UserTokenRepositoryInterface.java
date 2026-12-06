package crmtheater.layer.domain.repository;

import crmtheater.layer.domain.entity.UserTokenEntity;

public interface UserTokenRepositoryInterface {

    UserTokenEntity create(UserTokenEntity userTokenEntity);

    UserTokenEntity getByTokenAndRefreshToken(String token, String refreshToken);
}
