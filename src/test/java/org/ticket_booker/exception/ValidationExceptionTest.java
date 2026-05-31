package org.ticket_booker.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationExceptionTest {

    @Test
    void getHttpStatus_returns400() {
        ValidationException ex = new ValidationException("invalid stop");
        assertEquals(400, ex.getHttpStatus());
    }

    @Test
    void getMessage_returnsProvidedMessage() {
        ValidationException ex = new ValidationException("bad stop");
        assertEquals("bad stop", ex.getMessage());
    }

    @Test
    void isInstanceOfAppException() {
        assertInstanceOf(AppException.class, new ValidationException("x"));
    }
}
