package org.ticket_booker.utils;

import java.util.ArrayList;
import java.util.List;

import org.ticket_booker.exception.ValidationException;
import org.ticket_booker.models.Segment;
import org.ticket_booker.models.TripType;

public class SegmentUtil {

    public static List<Segment> getSegments(String origin, String destination, TripType tripType) {

        int start = StopUtil.getStopIndex(origin);
        int end = StopUtil.getStopIndex(destination);

        if (start == end) {
            throw new ValidationException("Origin and destination cannot be same");
        }

        List<Segment> segments = new ArrayList<>();

        if (start < end) {
            for (int i = start; i < end; i++) {
                segments.add(toSegment(i, tripType));
            }
        } else {
            for (int i = start - 1; i >= end; i--) {
                segments.add(toSegment(i, tripType));
            }
        }

        return segments;
    }

    private static Segment toSegment(int index, TripType tripType) {

        if (tripType == TripType.FORWARD) {
            return switch (index) {
                case 0 -> Segment.FORWARD_AB;
                case 1 -> Segment.FORWARD_BC;
                case 2 -> Segment.FORWARD_CD;
                default -> throw new ValidationException("Invalid segment index: " + index);
            };
        } else {
            return switch (index) {
                case 0 -> Segment.RETURN_AB;
                case 1 -> Segment.RETURN_BC;
                case 2 -> Segment.RETURN_CD;
                default -> throw new ValidationException("Invalid segment index: " + index);
            };
        }
    }
}