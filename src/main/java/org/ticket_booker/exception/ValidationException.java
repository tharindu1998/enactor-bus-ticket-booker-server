package org.ticket_booker.exception;

public class ValidationException extends AppException {
    // for validation errs
    public ValidationException(String message) {
        super(message, 400);
    }

}
