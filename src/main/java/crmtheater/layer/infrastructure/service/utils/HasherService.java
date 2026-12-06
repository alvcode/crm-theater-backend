package crmtheater.layer.infrastructure.service.utils;

import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

@Component
public class HasherService implements HasherServiceInterface {

    private static final String ALPHANUMERIC =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom = new SecureRandom();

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

    @Override
    public String generateRandomString(int length) {
        byte[] bytes = new byte[(length * 3 + 3) / 4];
        this.secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes)
                .substring(0, length);
    }

    @Override
    public String generateRandomStringWithoutSymbols(int length) {
        StringBuilder result = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            result.append(ALPHANUMERIC.charAt(this.secureRandom.nextInt(ALPHANUMERIC.length())));
        }

        return result.toString();
    }
}
