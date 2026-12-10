package crmtheater.layer.application.useCase.user;

import crmtheater.layer.application.DTO.user.EmailAndPasswordDTO;
import crmtheater.layer.application.DTO.user.UserDTO;
import crmtheater.layer.application.exception.user.UserAlreadyExistsException;
import crmtheater.layer.domain.dict.user.UserRoleEnum;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import crmtheater.layer.domain.service.factory.user.UserFactory;

import org.springframework.stereotype.Service;

@Service
public class RegisterByEmailUseCase {

    private final UserRepositoryInterface userRepository;
    private final UserFactory userFactory;

    public RegisterByEmailUseCase(
            UserRepositoryInterface userRepository,
            UserFactory userFactory
    ) {
        this.userRepository = userRepository;
        this.userFactory = userFactory;
    }

    public UserDTO handle(EmailAndPasswordDTO in) {
        boolean existsEmail = this.userRepository.existsByEmail(in.email());
        if (existsEmail) {
            throw new UserAlreadyExistsException("User already exists");
        }

        boolean existsSomeUsers = this.userRepository.existsSomeUsers();
        UserRoleEnum userRole;
        if (existsSomeUsers) {
            userRole = UserRoleEnum.ADMIN;
        } else {
            userRole = UserRoleEnum.SUPER_ADMIN;
        }

        UserEntity user = this.userRepository.save(
                this.userFactory.getNewUser(in.email(), null, in.password())
        );

        return new UserDTO(
                user.getId(),
                user.getEmail(),
                user.getPhone(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
