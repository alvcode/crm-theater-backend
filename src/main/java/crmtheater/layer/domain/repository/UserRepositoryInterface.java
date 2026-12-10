package crmtheater.layer.domain.repository;

import crmtheater.layer.domain.entity.UserEntity;

public interface UserRepositoryInterface {
    
    boolean existsSomeUsers();

    boolean existsByEmail(String email);

    UserEntity getByEmail(String email);

    UserEntity getByToken(String token, int expiredAt);

    UserEntity save(UserEntity user);
}
