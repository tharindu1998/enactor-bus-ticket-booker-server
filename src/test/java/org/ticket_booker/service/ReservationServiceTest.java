package org.ticket_booker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.InsufficientSeatsException;
import org.ticket_booker.exception.PaymentMismatchException;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.TripType;
import org.ticket_booker.models.requests.ReservationRequest;
import org.ticket_booker.models.responses.ReservationResponse;
import org.ticket_booker.repository.SeatRepository;

public class ReservationServiceTest {

    private SeatRepository seatRepository;
    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        seatRepository = new SeatRepository();
        reservationService = new ReservationService(seatRepository);
    }

    @Test
    void shouldReserveSeatsSuccessfully() {

        ReservationRequest request = new ReservationRequest();

        request.setTripType(TripType.FORWARD);
        request.setOrigin("A");
        request.setDestination("B");
        request.setPassengerCount(2);
        request.setPaymentAmount(100);

        ReservationResponse response = reservationService.reserve(request);

        assertNotNull(response.getReservationNumber());

        assertEquals(2, response.getSeatNumbers().size());

        assertEquals(100, response.getTotalPrice());

        assertNotNull(response.getJourneyInfo());
    }

    @Test
    void shouldThrowPaymentMismatchExceptionWhenPaymentIsIncorrect() {

        ReservationRequest request = new ReservationRequest();

        request.setTripType(TripType.RETURN);
        request.setOrigin("C");
        request.setDestination("B");
        request.setPassengerCount(2);

        request.setPaymentAmount(20000);

        assertThrows(
                PaymentMismatchException.class,
                () -> reservationService.reserve(request));
    }

    @Test
    void shouldThrowInsufficientSeatsExceptionWhenSeatsUnavailable() {

        // first will be reserving all seats
        seatRepository.reserveSeats(List.of(Segment.FORWARD_AB), 40);

        // then try again to reserve another 2
        ReservationRequest request = new ReservationRequest();

        request.setTripType(TripType.FORWARD);
        request.setOrigin("A");
        request.setDestination("B");
        request.setPassengerCount(2);
        request.setPaymentAmount(100);

        assertThrows(
                InsufficientSeatsException.class,
                () -> reservationService.reserve(request));
    }

    @Test
    void fullForwardTripShouldNotBlockReturnTrip() {

        ReservationRequest forwardReq = new ReservationRequest();
        forwardReq.setTripType(TripType.FORWARD);
        forwardReq.setOrigin("A");
        forwardReq.setDestination("D");
        forwardReq.setPassengerCount(40);
        forwardReq.setPaymentAmount(150 * 40);
        reservationService.reserve(forwardReq);

        ReservationRequest returnReq = new ReservationRequest();
        returnReq.setTripType(TripType.RETURN);
        returnReq.setOrigin("D");
        returnReq.setDestination("A");
        returnReq.setPassengerCount(1);
        returnReq.setPaymentAmount(150);
        ReservationResponse response = reservationService.reserve(returnReq);

        assertNotNull(response.getReservationNumber());
        assertEquals(1, response.getSeatNumbers().size());
    }

    @Test
    void shouldNotReuseSeatForSameSegment() {

        ReservationRequest request1 = new ReservationRequest();

        request1.setTripType(TripType.FORWARD);
        request1.setOrigin("A");
        request1.setDestination("B");
        request1.setPassengerCount(1);
        request1.setPaymentAmount(50);

        ReservationResponse response1 = reservationService.reserve(request1);

        ReservationRequest request2 = new ReservationRequest();

        request2.setTripType(TripType.FORWARD);
        request2.setOrigin("A");
        request2.setDestination("B");
        request2.setPassengerCount(1);
        request2.setPaymentAmount(50);

        ReservationResponse response2 = reservationService.reserve(request2);

        assertNotEquals(
                response1.getSeatNumbers().get(0),
                response2.getSeatNumbers().get(0));
    }
}
