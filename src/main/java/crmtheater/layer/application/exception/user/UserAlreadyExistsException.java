package crmtheater.layer.application.exception.user;

import crmtheater.layer.domain.exception.AbstractLogicException;

public class UserAlreadyExistsException extends AbstractLogicException {

    public UserAlreadyExistsException(String message) {
        super("error_user_already_exists", message);
    }
}
