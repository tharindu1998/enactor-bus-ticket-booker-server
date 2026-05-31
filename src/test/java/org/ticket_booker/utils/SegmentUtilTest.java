package org.ticket_booker.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.TripType;

public class SegmentUtilTest {

    @Test
    void shouldReturnABForAtoB() {
        assertEquals(List.of(Segment.FORWARD_AB), SegmentUtil.getSegments("A", "B", TripType.FORWARD));
    }

    @Test
    void shouldReturnBCForBtoC() {
        assertEquals(List.of(Segment.FORWARD_BC), SegmentUtil.getSegments("B", "C", TripType.FORWARD));
    }

    @Test
    void shouldReturnCDForCtoD() {
        assertEquals(List.of(Segment.FORWARD_CD), SegmentUtil.getSegments("C", "D", TripType.FORWARD));
    }

    @Test
    void shouldReturnABBCForAtoC() {
        assertEquals(List.of(Segment.FORWARD_AB, Segment.FORWARD_BC), SegmentUtil.getSegments("A", "C", TripType.FORWARD));
    }

    @Test
    void shouldReturnBCCDForBtoD() {
        assertEquals(List.of(Segment.FORWARD_BC, Segment.FORWARD_CD), SegmentUtil.getSegments("B", "D", TripType.FORWARD));
    }

    @Test
    void shouldReturnAllSegmentsForAtoD() {
        assertEquals(List.of(Segment.FORWARD_AB, Segment.FORWARD_BC, Segment.FORWARD_CD), SegmentUtil.getSegments("A", "D", TripType.FORWARD));
    }

    @Test
    void shouldReturnABForReverseBtoA() {
        assertEquals(List.of(Segment.RETURN_AB), SegmentUtil.getSegments("B", "A", TripType.RETURN));
    }

    @Test
    void shouldReturnBCForReverseCtoB() {
        assertEquals(List.of(Segment.RETURN_BC), SegmentUtil.getSegments("C", "B", TripType.RETURN));
    }

    @Test
    void shouldReturnCDForReverseDtoC() {
        assertEquals(List.of(Segment.RETURN_CD), SegmentUtil.getSegments("D", "C", TripType.RETURN));
    }

    @Test
    void shouldReturnBCABForReverseCtoA() {
        assertEquals(List.of(Segment.RETURN_BC, Segment.RETURN_AB), SegmentUtil.getSegments("C", "A", TripType.RETURN));
    }

    @Test
    void shouldReturnCDBCForReverseDtoB() {
        assertEquals(List.of(Segment.RETURN_CD, Segment.RETURN_BC), SegmentUtil.getSegments("D", "B", TripType.RETURN));
    }

    @Test
    void shouldReturnAllReverseSegmentsForDtoA() {
        assertEquals(List.of(Segment.RETURN_CD, Segment.RETURN_BC, Segment.RETURN_AB), SegmentUtil.getSegments("D", "A", TripType.RETURN));
    }

    @Test
    void shouldThrowValidationExceptionForSameOriginAndDestination() {
        assertThrows(ValidationException.class, () -> SegmentUtil.getSegments("B", "B", TripType.FORWARD));
    }

    @Test
    void shouldThrowValidationExceptionForInvalidOrigin() {
        assertThrows(ValidationException.class, () -> SegmentUtil.getSegments("X", "B", TripType.FORWARD));
    }

    @Test
    void shouldThrowValidationExceptionForInvalidDestination() {
        assertThrows(ValidationException.class, () -> SegmentUtil.getSegments("A", "Z", TripType.FORWARD));
    }
}
