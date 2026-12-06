package crmtheater.layer.application.exception.user;

import crmtheater.layer.domain.exception.AbstractLogicException;

public class InvalidCredentialsException extends AbstractLogicException {

    public InvalidCredentialsException(String message) {
        super("error_invalid_credentials", message);
    }
}
