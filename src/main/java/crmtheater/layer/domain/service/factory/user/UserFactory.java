package crmtheater.layer.domain.service.factory.user;

import crmtheater.layer.domain.dict.user.UserTokenDictionary;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class UserFactory {

    private final HasherServiceInterface hasherService;

    public UserFactory(HasherServiceInterface hasherService) {
        this.hasherService = hasherService;
    }

    public UserEntity getNewUser(String email, Long phone, String password) {
        Instant now = Instant.now();

        return new UserEntity(
                email,
                phone,
                this.hasherService.hashUserPassword(password),
                now,
                now
        );
    }

    public UserTokenEntity getNewToken(int userId) {
        int expiredAt = (int) (Instant.now().getEpochSecond()
                + UserTokenDictionary.TOKEN_LIFE_TIME_HOURS * 3600L);

        return new UserTokenEntity(
                userId,
                this.hasherService.generateRandomString(UserTokenDictionary.TOKEN_LENGTH),
                this.hasherService.generateRandomString(UserTokenDictionary.REFRESH_TOKEN_LENGTH),
                expiredAt
        );
    }
}
