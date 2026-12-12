package crmtheater.layer.application.useCase.user;

import crmtheater.layer.application.DTO.user.EmailAndPasswordDTO;
import crmtheater.layer.application.DTO.user.UserDTO;
import crmtheater.layer.application.exception.user.UserAlreadyExistsException;
import crmtheater.layer.domain.dict.rbac.UserRoleEnum;
import crmtheater.layer.domain.entity.UserEntity;
import crmtheater.layer.domain.repository.RbacRepositoryInterface;
import crmtheater.layer.domain.repository.UserRepositoryInterface;
import crmtheater.layer.domain.service.factory.user.UserFactory;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class RegisterByEmailUseCase {

    private final UserRepositoryInterface userRepository;
    private final RbacRepositoryInterface rbacRepository;
    private final TransactionTemplate transactionTemplate;
    private final UserFactory userFactory;

    public RegisterByEmailUseCase(
            UserRepositoryInterface userRepository,
            RbacRepositoryInterface rbacRepository,
            TransactionTemplate transactionTemplate,
            UserFactory userFactory
    ) {
        this.userRepository = userRepository;
        this.rbacRepository = rbacRepository;
        this.transactionTemplate = transactionTemplate;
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

        UserEntity userEntity = this.transactionTemplate.execute(status -> {
            UserEntity user = this.userRepository.save(
                this.userFactory.getNewUser(in.email(), null, in.password())
            );
            this.rbacRepository.assignRoles(user, List.of(userRole));
            return user;
        });

        return new UserDTO(
                userEntity.getId(),
                userEntity.getEmail(),
                userEntity.getPhone(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()
        );
    }
}
