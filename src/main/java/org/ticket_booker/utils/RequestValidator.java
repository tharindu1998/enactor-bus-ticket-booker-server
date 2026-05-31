package org.ticket_booker.utils;

import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.requests.AvailabilityRequest;
import org.ticket_booker.models.requests.ReservationRequest;

public class RequestValidator {

    private RequestValidator() {
    }

    public static void validate(ReservationRequest req) {
        if (req == null)
            throw new ValidationException("Request body is required");
        if (req.getOrigin() == null || req.getOrigin().isBlank())
            throw new ValidationException("Origin is required");
        if (req.getDestination() == null || req.getDestination().isBlank())
            throw new ValidationException("Destination is required");
        if (req.getTripType() == null)
            throw new ValidationException("Trip type is required");
        if (req.getPassengerCount() <= 0)
            throw new ValidationException("Passenger count must be greater than zero");
        if (req.getPaymentAmount() <= 0)
            throw new ValidationException("Payment amount must be greater than zero");
    }

    public static void validate(AvailabilityRequest req) {
        if (req == null)
            throw new ValidationException("Request body is required");
        if (req.getOrigin() == null || req.getOrigin().isBlank())
            throw new ValidationException("Origin is required");
        if (req.getDestination() == null || req.getDestination().isBlank())
            throw new ValidationException("Destination is required");
        if (req.getTripType() == null)
            throw new ValidationException("Trip type is required");
        if (req.getPassengerCount() <= 0)
            throw new ValidationException("Passenger count must be greater than zero");
    }
}
