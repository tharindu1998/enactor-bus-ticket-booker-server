package org.ticket_booker.exception;

public class PaymentMismatchException extends AppException {
    //for payment mismatces
    public PaymentMismatchException(int expected, int provided) {
        super("Payment mismatch: expected " + expected + " but received " + provided, 422);
    }
}
