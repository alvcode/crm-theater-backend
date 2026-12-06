package crmtheater.layer.domain.exception;

public abstract class AbstractLogicException extends RuntimeException {

    private final String errorKey;

    protected AbstractLogicException(String errorKey, String message) {
        super(message);
        this.errorKey = errorKey;
    }

    public String getErrorKey() {
        return errorKey;
    }
}
