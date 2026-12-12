package crmtheater.layer.domain.repository;

import java.util.List;

import crmtheater.layer.domain.dict.rbac.UserRoleEnum;
import crmtheater.layer.domain.entity.UserEntity;

public interface RbacRepositoryInterface {
    void assignRoles(UserEntity userEntity, List<UserRoleEnum> roles);
}
