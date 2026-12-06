package crmtheater.layer.domain.service.utils;

import crmtheater.layer.domain.entity.UserEntity;

public interface HasherServiceInterface {

    String hashUserPassword(String password);

    boolean isUserPasswordValid(UserEntity user, String password);

    String generateRandomString(int length);

    String generateRandomStringWithoutSymbols(int length);
}
