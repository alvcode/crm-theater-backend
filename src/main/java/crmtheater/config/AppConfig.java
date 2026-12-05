package crmtheater.config;

import crmtheater.layer.domain.service.factory.user.UserFactory;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserFactory userFactory(HasherServiceInterface hasherService) {
        return new UserFactory(hasherService);
    }
}
