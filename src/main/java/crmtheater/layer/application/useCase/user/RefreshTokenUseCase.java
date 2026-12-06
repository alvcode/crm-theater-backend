package crmtheater.layer.application.useCase.user;

import crmtheater.layer.application.DTO.user.RefreshTokenDTO;
import crmtheater.layer.application.exception.user.RefreshTokenNotFoundException;
import crmtheater.layer.domain.entity.UserTokenEntity;
import crmtheater.layer.domain.repository.UserTokenRepositoryInterface;
import crmtheater.layer.domain.service.factory.user.UserFactory;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenUseCase {

    private final UserTokenRepositoryInterface userTokenRepository;
    private final UserFactory userFactory;

    public RefreshTokenUseCase(
            UserTokenRepositoryInterface userTokenRepository,
            UserFactory userFactory
    ) {
        this.userTokenRepository = userTokenRepository;
        this.userFactory = userFactory;
    }

    public UserTokenEntity handle(RefreshTokenDTO in) {
        UserTokenEntity userTokenEntity = this.userTokenRepository.getByTokenAndRefreshToken(
                in.token(),
                in.refreshToken()
        );
        if (userTokenEntity == null) {
            throw new RefreshTokenNotFoundException("Токен не найден");
        }

        return this.userTokenRepository.create(
            this.userFactory.getNewToken(userTokenEntity.getUserId())
        );
    }
}
