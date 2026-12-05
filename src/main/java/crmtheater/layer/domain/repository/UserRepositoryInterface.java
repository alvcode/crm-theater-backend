package crmtheater.layer.domain.repository;

import crmtheater.layer.domain.entity.UserEntity;

public interface UserRepositoryInterface {

    UserEntity save(UserEntity user);
}
