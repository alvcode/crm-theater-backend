package crmtheater.layer.application.exception.user;

import crmtheater.layer.domain.exception.AbstractLogicException;

public class RefreshTokenNotFoundException extends AbstractLogicException {

    public RefreshTokenNotFoundException(String message) {
        super("error_refresh_token_not_found", message);
    }
}
