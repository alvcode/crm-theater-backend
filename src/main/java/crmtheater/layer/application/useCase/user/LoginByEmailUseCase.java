package crmtheater.layer.application.useCase.user;

import crmtheater.layer.application.DTO.user.EmailAndPasswordDTO;
import crmtheater.layer.application.exception.user.InvalidCredentialsException;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import crmtheater.layer.domain.repository.UserTokenRepositoryInterface;
import crmtheater.layer.domain.service.factory.user.UserFactory;
import crmtheater.layer.domain.service.utils.HasherServiceInterface;
import org.springframework.stereotype.Service;

@Service
public class LoginByEmailUseCase {

    private final UserRepositoryInterface userRepository;
    private final HasherServiceInterface hasherService;
    private final UserTokenRepositoryInterface userTokenRepository;
    private final UserFactory userFactory;

    public LoginByEmailUseCase(
            UserRepositoryInterface userRepository,
            HasherServiceInterface hasherService,
            UserTokenRepositoryInterface userTokenRepository,
            UserFactory userFactory
    ) {
        this.userRepository = userRepository;
        this.hasherService = hasherService;
        this.userTokenRepository = userTokenRepository;
        this.userFactory = userFactory;
    }

    public UserTokenEntity handle(EmailAndPasswordDTO in) {
        UserEntity userEntity = this.userRepository.getByEmail(in.email());
        if (userEntity == null) {
            throw new InvalidCredentialsException("Пользователь не найден");
        }

        boolean isPasswordValid = this.hasherService.isUserPasswordValid(userEntity, in.password());
        if (!isPasswordValid) {
            throw new InvalidCredentialsException("Неверный пароль");
        }

        return this.userTokenRepository.create(
            this.userFactory.getNewToken(userEntity.getId())
        );
    }
}
