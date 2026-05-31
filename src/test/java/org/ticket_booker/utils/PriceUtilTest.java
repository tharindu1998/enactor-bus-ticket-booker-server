package org.ticket_booker.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;


public class PriceUtilTest {

    @Test
    void shouldReturn50ForSingleSegmentAtoB() {
        assertEquals(50, PriceUtil.calculatePrice("A", "B"));
    }

    @Test
    void shouldReturn50ForSingleSegmentBtoC() {
        assertEquals(50, PriceUtil.calculatePrice("B", "C"));
    }

    @Test
    void shouldReturn50ForSingleSegmentCtoD() {
        assertEquals(50, PriceUtil.calculatePrice("C", "D"));
    }

    @Test
    void shouldReturn100ForTwoSegmentsAtoC() {
        assertEquals(100, PriceUtil.calculatePrice("A", "C"));
    }

    @Test
    void shouldReturn100ForTwoSegmentsBtoD() {
        assertEquals(100, PriceUtil.calculatePrice("B", "D"));
    }

    @Test
    void shouldReturn150ForThreeSegmentsAtoD() {
        assertEquals(150, PriceUtil.calculatePrice("A", "D"));
    }

    @Test
    void shouldReturn50ForReverseSegmentBtoA() {
        assertEquals(50, PriceUtil.calculatePrice("B", "A"));
    }

    @Test
    void shouldReturn100ForReverseSegmentCtoA() {
        assertEquals(100, PriceUtil.calculatePrice("C", "A"));
    }

    @Test
    void shouldReturn150ForReverseSegmentDtoA() {
        assertEquals(150, PriceUtil.calculatePrice("D", "A"));
    }

    @Test
    void shouldThrowValidationExceptionForInvalidOrigin() {
        assertThrows(ValidationException.class, () -> PriceUtil.calculatePrice("X", "B"));
    }

    @Test
    void shouldThrowValidationExceptionForInvalidDestination() {
        assertThrows(ValidationException.class, () -> PriceUtil.calculatePrice("A", "Z"));
    }
}
