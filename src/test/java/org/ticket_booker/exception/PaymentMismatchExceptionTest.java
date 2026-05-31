package org.ticket_booker.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentMismatchExceptionTest {

    @Test
    void getHttpStatus_returns422() {
        PaymentMismatchException ex = new PaymentMismatchException(100, 50);
        assertEquals(422, ex.getHttpStatus());
    }

    @Test
    void getMessage_includesBothAmounts() {
        PaymentMismatchException ex = new PaymentMismatchException(150, 100);
        assertTrue(ex.getMessage().contains("150"));
        assertTrue(ex.getMessage().contains("100"));
        assertTrue(ex.getMessage().contains("expected"));
        assertTrue(ex.getMessage().contains("received"));
    }
}
