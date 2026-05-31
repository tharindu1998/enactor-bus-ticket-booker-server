package org.ticket_booker.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;

public class StopUtilTest {

    @Test
    void shouldReturnCorrectIndexForStopA() {
        assertEquals(0, StopUtil.getStopIndex("A"));
    }

    @Test
    void shouldReturnCorrectIndexForStopB() {
        assertEquals(1, StopUtil.getStopIndex("B"));
    }

    @Test
    void shouldReturnCorrectIndexForStopC() {
        assertEquals(2, StopUtil.getStopIndex("C"));
    }

    @Test
    void shouldReturnCorrectIndexForStopD() {
        assertEquals(3, StopUtil.getStopIndex("D"));
    }

    @Test
    void shouldThrowValidationExceptionForInvalidStop() {
        assertThrows(ValidationException.class, () -> StopUtil.getStopIndex("E"));
    }

    @Test
    void shouldThrowValidationExceptionForLowercaseStop() {
        assertThrows(ValidationException.class, () -> StopUtil.getStopIndex("a"));
    }

    @Test
    void shouldThrowValidationExceptionForEmptyString() {
        assertThrows(ValidationException.class, () -> StopUtil.getStopIndex(""));
    }

}
