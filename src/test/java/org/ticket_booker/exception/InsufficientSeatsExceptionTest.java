package org.ticket_booker.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InsufficientSeatsExceptionTest {

    @Test
    void getHttpStatus_returns409() {
        InsufficientSeatsException ex = new InsufficientSeatsException(3);
        assertEquals(409, ex.getHttpStatus());
    }

    @Test
    void getMessage_includesRequestedCount() {
        InsufficientSeatsException ex = new InsufficientSeatsException(5);
        assertTrue(ex.getMessage().contains("5"));
        assertTrue(ex.getMessage().contains("passenger"));
    }

    @Test
    void getMessage_withOnePassenger_includesCount() {
        InsufficientSeatsException ex = new InsufficientSeatsException(1);
        assertTrue(ex.getMessage().contains("1"));
    }
}
