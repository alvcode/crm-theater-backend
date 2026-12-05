package crmtheater.layer.infrastructure.service.utils;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class HasherService implements HasherServiceInterface {

    private final PasswordEncoder passwordEncoder;

    public HasherService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String hashUserPassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public boolean isUserPasswordValid(UserEntity user, String password) {
        return passwordEncoder.matches(password, user.getPassword());
    }
}
