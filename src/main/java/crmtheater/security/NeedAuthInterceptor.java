package crmtheater.security;

import crmtheater.attribute.NeedAuth;
import crmtheater.layer.domain.dict.user.UserTokenDictionary;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Instant;

@Component
public class NeedAuthInterceptor implements HandlerInterceptor {

    public static final String AUTHENTICATED_USER_ATTRIBUTE = "crmtheater.authenticatedUser";

    private final UserRepositoryInterface userRepository;
    private final MessageSource messageSource;

    public NeedAuthInterceptor(UserRepositoryInterface userRepository, MessageSource messageSource) {
        this.userRepository = userRepository;
        this.messageSource = messageSource;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        NeedAuth needAuth = handlerMethod.getMethodAnnotation(NeedAuth.class);
        if (needAuth == null || !needAuth.required()) {
            return true;
        }

        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw this.unauthorized();
        }

        String token = header.substring(7);
        if (!this.isTokenValid(token)) {
            throw this.unauthorized();
        }

        UserEntity user = this.userRepository.getByToken(token, (int) Instant.now().getEpochSecond());
        if (user == null) {
            throw this.unauthorized();
        }

        request.setAttribute(AUTHENTICATED_USER_ATTRIBUTE, user);

        return true;
    }

    private boolean isTokenValid(String token) {
        return token.length() == UserTokenDictionary.TOKEN_LENGTH
                && token.chars().noneMatch(Character::isWhitespace);
    }

    private ResponseStatusException unauthorized() {
        String message = this.messageSource.getMessage(
                "error_you_are_unauthorized",
                null,
                "You are not logged in",
                LocaleContextHolder.getLocale()
        );

        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, message);
    }
}
