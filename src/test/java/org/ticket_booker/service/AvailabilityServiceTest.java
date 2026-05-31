package org.ticket_booker.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.TripType;
import org.ticket_booker.models.requests.AvailabilityRequest;
import org.ticket_booker.models.responses.AvailabilityResponse;
import org.ticket_booker.repository.SeatRepository;

public class AvailabilityServiceTest {

    private SeatRepository seatRepository;
    private AvailabilityService availabilityService;

    @BeforeEach
    void setUp() {
        seatRepository = new SeatRepository();
        availabilityService = new AvailabilityService(seatRepository);
    }

    @Test
    void shouldReturnAvailableSeatsSuccessfully() {

        AvailabilityRequest request = new AvailabilityRequest("B", "A", 2, TripType.RETURN, "2026-12-09");

        AvailabilityResponse response = availabilityService.checkSeatAvailability(request);

        assertTrue(response.isAvailable());

        assertEquals(2, response.getSeatNumbers().size());
        assertEquals(50, response.getPricePerTicket());

        assertEquals(100, response.getTotalPrice());

        assertNotNull(response.getQuoteId());
    }

    @Test
    void shouldReturnUnavailableWhenNotEnoughSeats() {

        // Reserve all seats first
        seatRepository.reserveSeats(List.of(Segment.RETURN_AB), 40);

        AvailabilityRequest request = new AvailabilityRequest("B", "A", 3, TripType.RETURN,"2026-12-09");


        AvailabilityResponse response = availabilityService.checkSeatAvailability(request);

        assertFalse(response.isAvailable());

        assertEquals(0, response.getSeatNumbers().size());

        assertEquals(50, response.getPricePerTicket());

        assertEquals(0, response.getTotalPrice());
    }

    @Test
    void shouldReturnValidationErrorWhenUserEnterSeatCountMoreThanMaxCount(){
        
        AvailabilityRequest request = new AvailabilityRequest("A", "B", 45, TripType.FORWARD,"2026-12-09");

        assertThrows(ValidationException.class,()->availabilityService.checkSeatAvailability(request));
    }

        @Test
    void shouldReturnOnlyRequestedSeatCount() {

        AvailabilityRequest request = new AvailabilityRequest("B","C",3,TripType.FORWARD,"2026-12-09"
        );

        AvailabilityResponse response = availabilityService.checkSeatAvailability(request);

        assertEquals(3, response.getSeatNumbers().size());
    }

    @Test
    void shouldCalculateCorrectTotalPrice() {

        AvailabilityRequest request = new AvailabilityRequest("A","D", 4,  TripType.FORWARD,"2026-12-09");

        AvailabilityResponse response = availabilityService.checkSeatAvailability(request);

        assertEquals(response.getPricePerTicket() * 4,response.getTotalPrice());
    }

    @Test
    void shouldReturnEmptySeatListWhenUnavailable() {

        seatRepository.reserveSeats(List.of(Segment.RETURN_BC), 40);

        AvailabilityRequest request = new AvailabilityRequest("C","B",4,TripType.RETURN,"2026-12-09");

        
        AvailabilityResponse response = availabilityService.checkSeatAvailability(request);

        assertTrue(response.getSeatNumbers().isEmpty());
    }

}
