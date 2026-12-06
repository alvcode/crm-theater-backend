package crmtheater.listener;

import crmtheater.layer.domain.exception.AbstractLogicException;
import crmtheater.response.ErrorResponse;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestControllerAdvice
public class ValidationExceptionListener {

    private static final Logger log = LoggerFactory.getLogger(ValidationExceptionListener.class);

    private final MessageSource messageSource;
    private final Environment environment;

    public ValidationExceptionListener(MessageSource messageSource, Environment environment) {
        this.messageSource = messageSource;
        this.environment = environment;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return this.build(HttpStatus.UNPROCESSABLE_CONTENT, message.isBlank() ? exception.getMessage() : message);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<ErrorResponse> handleHandlerMethodValidation(HandlerMethodValidationException exception) {
        String message = Stream.concat(
                        exception.getParameterValidationResults().stream()
                                .flatMap(result -> result.getResolvableErrors().stream()),
                        exception.getCrossParameterValidationResults().stream()
                )
                .map(MessageSourceResolvable::getDefaultMessage)
                .filter(Objects::nonNull)
                .collect(Collectors.joining("; "));

        return this.build(HttpStatus.BAD_REQUEST, message.isBlank() ? exception.getMessage() : message);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException exception) {
        String message = exception.getConstraintViolations().stream()
                .map(violation -> violation.getPropertyPath() + ": " + violation.getMessage())
                .collect(Collectors.joining("; "));

        return this.build(HttpStatus.BAD_REQUEST, message);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNotReadable(HttpMessageNotReadableException exception) {
        return this.build(HttpStatus.BAD_REQUEST,
                this.translate("error_malformed_request_body", "Malformed request body"));
    }

    @ExceptionHandler(AbstractLogicException.class)
    public ResponseEntity<ErrorResponse> handleLogic(AbstractLogicException exception) {
        String message = this.translate(exception.getErrorKey(), exception.getMessage());
        return this.build(HttpStatus.UNPROCESSABLE_CONTENT, message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleAll(Exception exception) {
        if (exception instanceof org.springframework.web.ErrorResponse errorResponse
                && errorResponse.getStatusCode().is4xxClientError()) {
            String detail = errorResponse.getBody().getDetail();
            String message = detail != null ? detail : exception.getMessage();
            return this.build(errorResponse.getStatusCode(), message);
        }

        log.error("Unhandled exception", exception);

        if (this.environment.matchesProfiles("dev")) {
            return this.build(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getClass().getSimpleName() + ": " + exception.getMessage(),
                    this.stackTrace(exception)
            );
        }

        return this.build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                this.translate("error_internal_server_error", "Internal Server Error"));
    }

    private String stackTrace(Exception exception) {
        StringWriter writer = new StringWriter();
        exception.printStackTrace(new PrintWriter(writer));
        return writer.toString();
    }

    private String translate(String code, String defaultMessage) {
        return messageSource.getMessage(code, null, defaultMessage, LocaleContextHolder.getLocale());
    }

    private ResponseEntity<ErrorResponse> build(HttpStatusCode status, String message) {
        return this.build(status, message, null);
    }

    private ResponseEntity<ErrorResponse> build(HttpStatusCode status, String message, String trace) {
        return ResponseEntity.status(status).body(new ErrorResponse(message, status.value(), 0, trace));
    }
}
