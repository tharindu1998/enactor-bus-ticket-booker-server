package org.ticket_booker.exception;

public class InsufficientSeatsException extends AppException {
    // when no seats available
    public InsufficientSeatsException(int requested) {
        super("Not enough seats available for " + requested + " passenger(s)", 409);
    }
}
