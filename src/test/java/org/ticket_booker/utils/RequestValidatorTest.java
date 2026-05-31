package org.ticket_booker.utils;

import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.TripType;
import org.ticket_booker.models.requests.AvailabilityRequest;
import org.ticket_booker.models.requests.ReservationRequest;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RequestValidatorTest {

    
    //tests for reservation
    @Test
    void nullReservationRequest_throwsValidationException() {
        assertThrows(ValidationException.class, () -> RequestValidator.validate((ReservationRequest) null));
    }

    @Test
    void nullOrigin_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setOrigin(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void blankOrigin_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setOrigin("   ");
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void nullDestination_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setDestination(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void blankDestination_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setDestination("   ");
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void nullTripType_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setTripType(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void zeroPassengerCount_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setPassengerCount(0);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void negativePassengerCount_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setPassengerCount(-1);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void zeroPaymentAmount_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setPaymentAmount(0);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void negativePaymentAmount_throwsValidationException() {
        ReservationRequest req = validReservationRequest();
        req.setPaymentAmount(-50);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void validReservationRequest_doesNotThrow() {
        assertDoesNotThrow(() -> RequestValidator.validate(validReservationRequest()));
    }

    //tests fr availability
    @Test
    void nullAvailabilityRequest_throwsValidationException() {
        assertThrows(ValidationException.class, () -> RequestValidator.validate((AvailabilityRequest) null));
    }

    @Test
    void availabilityNullOrigin_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setOrigin(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void availabilityBlankOrigin_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setOrigin("   ");
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void availabilityNullDestination_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setDestination(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void availabilityNullTripType_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setTripType(null);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void availabilityZeroPassengerCount_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setPassengerCount(0);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void availabilityNegativePassengerCount_throwsValidationException() {
        AvailabilityRequest req = validAvailabilityRequest();
        req.setPassengerCount(-1);
        assertThrows(ValidationException.class, () -> RequestValidator.validate(req));
    }

    @Test
    void validAvailabilityRequest_doesNotThrow() {
        assertDoesNotThrow(() -> RequestValidator.validate(validAvailabilityRequest()));
    }


    //sample requests
    private ReservationRequest validReservationRequest() {
        ReservationRequest req = new ReservationRequest();
        req.setTripType(TripType.FORWARD);
        req.setOrigin("A");
        req.setDestination("B");
        req.setPassengerCount(1);
        req.setPaymentAmount(50);
        return req;
    }

    private AvailabilityRequest validAvailabilityRequest() {
        AvailabilityRequest req = new AvailabilityRequest();
        req.setOrigin("A");
        req.setDestination("B");
        req.setTripType(TripType.FORWARD);
        req.setPassengerCount(2);
        return req;
    }
}
