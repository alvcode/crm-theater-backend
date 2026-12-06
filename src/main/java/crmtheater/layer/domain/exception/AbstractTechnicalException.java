package crmtheater.layer.domain.exception;

public abstract class AbstractTechnicalException extends RuntimeException {

    protected AbstractTechnicalException(String message) {
        super(message);
    }

    protected AbstractTechnicalException(String message, Throwable cause) {
        super(message, cause);
    }
}
