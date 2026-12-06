package crmtheater.layer.domain.service.factory.user;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;

import java.time.Instant;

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
                hasherService.hashUserPassword(password),
                now,
                now
        );
    }
}
