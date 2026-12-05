package crmtheater.layer.application.useCase.user;

import crmtheater.layer.domain.repository.UserRepositoryInterface;
import org.springframework.stereotype.Service;

@Service
public class RegisterByEmailUseCase {

    private final UserRepositoryInterface userRepository;

    public RegisterByEmailUseCase(UserRepositoryInterface userRepository) {
        this.userRepository = userRepository;
    }

//    public function handle() {
//
//    }
}
