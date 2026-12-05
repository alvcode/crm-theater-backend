package crmtheater.layer.domain.service.factory.user;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class UserFactory {

    private final HasherServiceInterface hasherService;

    public UserFactory(HasherServiceInterface hasherService) {
        this.hasherService = hasherService;
    }

    public UserEntity getNewUser(String email, Long phone, String password) {
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);

        return new UserEntity(
                email,
                phone,
                hasherService.hashUserPassword(password),
                now,
                now
        );
    }
}
