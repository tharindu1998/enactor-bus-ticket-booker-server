package org.ticket_booker.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.JourneyInfo;
import org.ticket_booker.models.TripType;

public class JourneyTimeUtilTest {

    @Test
    void shouldSetCorrectDepartureTimeForForwardTrip() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.FORWARD, "A", "D");
        assertEquals("08:00 AM", info.getDepartureTime());
    }

    @Test
    void shouldSetCorrectArrivalTimeForForwardTrip() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.FORWARD, "A", "D");
        assertEquals("12:00 PM", info.getArrivalTime());
    }

    @Test
    void shouldSetCorrectDepartureTimeForReturnTrip() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.RETURN, "D", "A");
        assertEquals("05:00 PM", info.getDepartureTime());
    }

    @Test
    void shouldSetCorrectArrivalTimeForReturnTrip() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.RETURN, "D", "A");
        assertEquals("09:00 PM", info.getArrivalTime());
    }

    @Test
    void shouldSetOriginOnJourneyInfo() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.FORWARD, "B", "D");
        assertEquals("B", info.getOrigin());
    }

    @Test
    void shouldSetDestinationOnJourneyInfo() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.FORWARD, "B", "D");
        assertEquals("D", info.getDestination());
    }

    @Test
    void shouldSetTripTypeOnJourneyInfo() {
        JourneyInfo info = JourneyTimeUtil.build(TripType.RETURN, "C", "A");
        assertEquals(TripType.RETURN, info.getTripType());
    }

    @Test
    void shouldThrowValidationExceptionForNullTripType() {
        assertThrows(ValidationException.class, () -> JourneyTimeUtil.build(null, "A", "D"));
    }
}
