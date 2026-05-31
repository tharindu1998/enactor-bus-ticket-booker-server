package org.ticket_booker.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.InsufficientSeatsException;
import org.ticket_booker.models.Segment;

public class SeatRepositoryTest {

    private SeatRepository seatRepository;

    @BeforeEach
    void setUp() {
        seatRepository = new SeatRepository();
    }

    @Test
    void shouldReserveSeatsSuccessfully() {

        List<Segment> segments = List.of(
                Segment.FORWARD_AB,
                Segment.FORWARD_BC);

        List<String> seats = seatRepository.reserveSeats(segments, 2);

        assertEquals(2, seats.size());

        List<String> remaining = seatRepository.peekAvailableSeats(segments);

        assertEquals(38, remaining.size());
    }

    @Test
    void shouldThrowExceptionWhenNotEnoughSeats() {
        List<Segment> segments = List.of(
                Segment.FORWARD_BC);

        seatRepository.reserveSeats(segments, 40);

        assertThrows(InsufficientSeatsException.class, () -> seatRepository.reserveSeats(segments, 10));

    }

    // Test to check whether same seat allocation is rejected for same overlapping segments
    @Test
    void notAllowSameSeatForOverlappingSegments() {

        List<String> firstBooking = seatRepository.reserveSeats(List.of(Segment.FORWARD_AB), 1);
        List<String> secondBooking = seatRepository.reserveSeats(List.of(Segment.FORWARD_AB), 1);

        assertNotEquals(firstBooking.get(0), secondBooking.get(0));
    }


    @Test
    void shouldReduceAvailabilityAfterReservation() {

        List<Segment> segments = List.of(Segment.FORWARD_CD);

        seatRepository.reserveSeats(segments, 3);

        List<String> available = seatRepository.peekAvailableSeats(segments);

        assertEquals(37, available.size());
    }

    @Test
    void shouldReturnAllSeatsInitiallyAvailable() {

        List<String> available = seatRepository.peekAvailableSeats(List.of(Segment.FORWARD_BC));

        assertEquals(40, available.size());

    }

    @Test
    void forwardBookingShouldNotBlockReturnSeats() {
        seatRepository.reserveSeats(List.of(Segment.FORWARD_AB), 40);
        assertEquals(40, seatRepository.peekAvailableSeats(List.of(Segment.RETURN_AB)).size());
    }

    @Test
    void returnBookingShouldNotBlockForwardSeats() {
        seatRepository.reserveSeats(List.of(Segment.RETURN_CD), 40);
        assertEquals(40, seatRepository.peekAvailableSeats(List.of(Segment.FORWARD_CD)).size());
    }

    @Test
    void sameSeatCanBeBookedOnBothTripsForSameLeg() {
        List<String> forwardSeats = seatRepository.reserveSeats(List.of(Segment.FORWARD_BC), 1);
        List<String> returnAvailable = seatRepository.peekAvailableSeats(List.of(Segment.RETURN_BC));
        assertTrue(returnAvailable.contains(forwardSeats.get(0)));
    }
}
